package com.example.parcial2_pnc_00038623.repository;


import com.example.parcial2_pnc_00038623.entity.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProviderRepository extends JpaRepository<MagicProvider, Long> {
    Optional<MagicProvider> findByNameIgnoreCase(String name);
}
