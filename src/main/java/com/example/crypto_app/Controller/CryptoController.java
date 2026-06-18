package com.example.crypto_app.Controller;

//Crypto Data
//CryptoService
import com.example.crypto_app.Service.CryptoService;
import com.example.crypto_app.backend.CryptoData;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CryptoController {

    private final CryptoService cryptoService;

    public CryptoController(CryptoService cryptoService) {
        this.cryptoService = cryptoService;
    }

    @GetMapping("/")
    public String showDashboard(Model model) {
        model.addAttribute("cryptos", cryptoService.getTopCryptos());
        return "dashboard";
    }

    @GetMapping("/crypto/{symbol}")
    public String showDetails(@PathVariable String symbol, Model model) {
        CryptoData crypto = cryptoService.getCryptoBySymbol(symbol);
        if (crypto == null) {
            return "redirect:/";
        }
        model.addAttribute("crypto", crypto);
        return "detail";
    }
}
