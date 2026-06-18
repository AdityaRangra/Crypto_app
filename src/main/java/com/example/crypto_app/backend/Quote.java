package com.example.crypto_app.backend;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Quote {
    private double price;
    @JsonProperty("volume_24h")
    private double volume24h;
    @JsonProperty("percent_change_24h")
    private double percentChange24h;
    @JsonProperty("percent_change_7d")
    private double percentChange7d;
    @JsonProperty("market_cap")
    private double marketCap;

    // Getters and Setters
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getVolume24h() { return volume24h; }
    public void setVolume24h(double volume24h) { this.volume24h = volume24h; }
    public double getPercentChange24h() { return percentChange24h; }
    public void setPercentChange24h(double percentChange24h) { this.percentChange24h = percentChange24h; }
    public double getPercentChange7d() { return percentChange7d; }
    public void setPercentChange7d(double percentChange7d) { this.percentChange7d = percentChange7d; }
    public double getMarketCap() { return marketCap; }
    public void setMarketCap(double marketCap) { this.marketCap = marketCap; }
}
