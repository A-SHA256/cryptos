package com.example.cryptos.dto;

public class CryptoDTO {
    private String id;
    private String name;
    private String symbol;
    private String image;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getImage() {
        return image;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
