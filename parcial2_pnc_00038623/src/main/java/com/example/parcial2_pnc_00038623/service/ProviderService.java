package com.example.parcial2_pnc_00038623.service;


import com.example.parcial2_pnc_00038623.dto.ProviderRequestDTO;
import com.example.parcial2_pnc_00038623.dto.ProviderResponseDTO;

import java.util.List;

public interface ProviderService {
    ProviderResponseDTO createProvider(ProviderRequestDTO dto);
    ProviderResponseDTO getProviderById(Long id);
    List<ProviderResponseDTO> getAllProviders();
    ProviderResponseDTO updateProvider(Long id, ProviderRequestDTO dto);
    void deleteProvider(Long id);
}