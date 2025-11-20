package com.example.cryptos.service;

import com.example.cryptos.dto.CryptoDTO;
import com.example.cryptos.exception.ObjectNotFoundEx;
import com.example.cryptos.mapper.CryptoMapper;
import com.example.cryptos.model.Crypto;
import com.example.cryptos.repository.CryptoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class CryptoService {
    private final CryptoRepository cryptoRepository;
    private final CryptoMapper cryptoMapper;
    private final RestTemplate restTemplate;

    public CryptoService(CryptoRepository cryptoRepository) {
        this.cryptoRepository = cryptoRepository;
        this.restTemplate = new RestTemplate();
        this.cryptoMapper = new CryptoMapper();
    }

    public List<CryptoDTO> getCryptos() {
        String url = "https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd";
        CryptoDTO[] externalCryptos = restTemplate.getForObject(url, CryptoDTO[].class);
        if (externalCryptos == null || externalCryptos.length == 0) {
            throw new ObjectNotFoundEx("Fetch failed");
        }
        List<Crypto> cryptosToRepo = Arrays.stream(externalCryptos)
                .filter(dto -> !cryptoRepository.existsByName(dto.getName()))
                .limit(10)
                .map(cryptoMapper::fromDTO)
                .toList();
        return cryptoRepository.saveAll(cryptosToRepo).stream().map(cryptoMapper::toDTO).toList();
    }
}
