package com.example.cryptos.repository;

import com.example.cryptos.dto.CryptoDTO;
import com.example.cryptos.model.Crypto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CryptoRepository extends JpaRepository<Crypto, String> {
    boolean existsByName(String name);
    Optional<Crypto> findByName(String name);
}
