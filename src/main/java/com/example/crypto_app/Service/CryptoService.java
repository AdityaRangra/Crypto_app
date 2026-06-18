package com.example.crypto_app.Service;
// cryptoData
// CryptoResponse
import com.example.crypto_app.backend.CryptoData;
import com.example.crypto_app.backend.CryptoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class CryptoService {

    @Value("${coinmarketcap.api.key}")
    private String apiKey;

    @Value("${coinmarketcap.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    // In-memory simple cache to preserve free-tier credits
    private List<CryptoData> cachedData = new ArrayList<>();
    private long lastFetchedTime = 0;
    private static final long CACHE_DURATION = 60000; // Cache for 1 minute

    public List<CryptoData> getTopCryptos() {
        long currentTime = System.currentTimeMillis();
        if ((currentTime - lastFetchedTime) < CACHE_DURATION && !cachedData.isEmpty()) {
            return cachedData;
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("X-CMC_PRO_API_KEY", apiKey);
            headers.set("Accept", "application/json");
            HttpEntity<String> entity = new HttpEntity<>(headers);

            // Fetch top 20 currencies using standard URL params
            String urlWithParams = apiUrl + "?start=1&limit=20&convert=USD";
            ResponseEntity<CryptoResponse> response = restTemplate.exchange(
                    urlWithParams, HttpMethod.GET, entity, CryptoResponse.class);

            if (response.getBody() != null) {
                this.cachedData = response.getBody().getData();
                this.lastFetchedTime = currentTime;
            }
        } catch (Exception e) {
            // Log exception; return last known cache configuration if API errors out
            System.err.println("Error fetching data from CoinMarketCap: " + e.getMessage());
        }
        return cachedData;
    }

    public CryptoData getCryptoBySymbol(String symbol) {
        return getTopCryptos().stream()
                .filter(crypto -> crypto.getSymbol().equalsIgnoreCase(symbol))
                .findFirst()
                .orElse(null);
    }
}
