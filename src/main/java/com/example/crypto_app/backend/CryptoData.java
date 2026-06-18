package com.example.crypto_app.backend;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class CryptoData {
    private int id;
    private String name;
    private String symbol;
    @JsonProperty("cmc_rank")
    private int cmcRank;
    @JsonProperty("circulating_supply")
    private double circulatingSupply;
    @JsonProperty("max_supply")
    private Double maxSupply;
    private Map<String, Quote> quote;

    public Quote getUsdQuote() {
        return quote != null ? quote.get("USD") : null;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public int getCmcRank() { return cmcRank; }
    public void setCmcRank(int cmcRank) { this.cmcRank = cmcRank; }
    public double getCirculatingSupply() { return circulatingSupply; }
    public void setCirculatingSupply(double circulatingSupply) { this.circulatingSupply = circulatingSupply; }
    public Double getMaxSupply() { return maxSupply; }
    public void setMaxSupply(Double maxSupply) { this.maxSupply = maxSupply; }
    public Map<String, Quote> getQuote() { return quote; }
    public void setQuote(Map<String, Quote> quote) { this.quote = quote; }
}
