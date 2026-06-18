package com.example.crypto_app.backend;


import java.util.List;

public class CryptoResponse {
    private List<CryptoData> data;

    public List<CryptoData> getData() { return data; }
    public void setData(List<CryptoData> data) { this.data = data; }
}
