package com.example.cryptos.controller;

import com.example.cryptos.dto.CryptoDTO;
import com.example.cryptos.exception.ObjectNotFoundEx;
import com.example.cryptos.service.CryptoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cryptos")
public class CryptoController {
    private final CryptoService service;
    public CryptoController(CryptoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CryptoDTO>> getCryptos() {
        List<CryptoDTO> cryptos = service.getCryptos();
        if(cryptos.isEmpty()) throw new ObjectNotFoundEx("No cryptos");
        return ResponseEntity.ok(cryptos);
    }
}
