package com.example.cryptos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "cryptos")
public class Crypto {
    @Id
    private String id;

    @Column(unique = true)
    private String name;

    @NotBlank
    private String symbol;

    @NotBlank
    private String image;

    public Crypto(){}
    public Crypto(String id, String name, String symbol, String image) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.image = image;
    }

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
