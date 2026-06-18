package com.example.crypto_app.WebSocket;

//CryptoData
import com.example.crypto_app.Service.CryptoService;
import com.example.crypto_app.backend.CryptoData;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
@EnableScheduling
public class CryptoStreamService {

    private final CryptoService cryptoService;
    private final SimpMessagingTemplate messagingTemplate;
    private final Random random = new Random();

    public CryptoStreamService(CryptoService cryptoService, SimpMessagingTemplate messagingTemplate) {
        this.cryptoService = cryptoService;
        this.messagingTemplate = messagingTemplate;
    }

    // Runs every 2000 milliseconds (2 seconds)
    @Scheduled(fixedRate = 2000)
    public void broadcastLivePriceUpdates() {
        try {
            List<CryptoData> currentCryptos = cryptoService.getTopCryptos();

            // 1. Protective Null Check (Prevents the most common crash)
            if (currentCryptos == null || currentCryptos.isEmpty()) {
                return;
            }

            for (CryptoData crypto : currentCryptos) {
                // 2. Deep Null Check for missing quote data or symbols
                if (crypto.getUsdQuote() == null || crypto.getSymbol() == null) continue;

                double originalPrice = crypto.getUsdQuote().getPrice();
                // Simulate a realistic micro-fluctuation
                double percentageChange = (random.nextDouble() * 0.3) - 0.15;
                double structuralDelta = originalPrice * (percentageChange / 100);
                double simulatedNewPrice = originalPrice + structuralDelta;

                // Overwrite the in-memory cache price for consistency
                crypto.getUsdQuote().setPrice(simulatedNewPrice);

                // Package metadata payload
                Map<String, Object> updatePayload = new HashMap<>();
                updatePayload.put("symbol", crypto.getSymbol());
                updatePayload.put("price", simulatedNewPrice);
                updatePayload.put("change24h", crypto.getUsdQuote().getPercentChange24h() + (percentageChange * 0.1));
                updatePayload.put("timestamp", System.currentTimeMillis());

                // Cast payload explicitly to Object to resolve method ambiguity
                messagingTemplate.convertAndSend("/topic/live-prices/" + crypto.getSymbol().toUpperCase(), (Object) updatePayload);
            }

        } catch (Exception e) {
            // 3. X-Ray Logging: This will print exactly what broke and on which line
            System.err.println("🔴 CRITICAL ERROR IN SCHEDULED TASK: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
