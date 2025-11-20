package com.example.cryptos.mapper;

import com.example.cryptos.dto.CryptoDTO;
import com.example.cryptos.model.Crypto;

public class CryptoMapper {
    public Crypto fromDTO(CryptoDTO dto) {
        Crypto crypto = new Crypto();
        crypto.setId(dto.getId());
        crypto.setName(dto.getName());
        crypto.setSymbol(dto.getSymbol());
        crypto.setImage(dto.getImage());
        return crypto;
    }

    public CryptoDTO toDTO(Crypto crypto) {
        CryptoDTO dto = new CryptoDTO();
        dto.setId(crypto.getId());
        dto.setName(crypto.getName());
        dto.setSymbol(crypto.getSymbol());
        dto.setImage(crypto.getImage());
        return dto;
    }
}
