package com.example.parcial2_pnc_00038623.service;


import com.example.parcial2_pnc_00038623.dto.ArtefactRequestDTO;
import com.example.parcial2_pnc_00038623.dto.ArtefactResponseDTO;
import com.example.parcial2_pnc_00038623.enums.MagicType;

import java.math.BigDecimal;
import java.util.List;

public interface ArtefactService {
    ArtefactResponseDTO createArtefact(ArtefactRequestDTO dto);
    List<ArtefactResponseDTO> getAllArtefacts(MagicType category, BigDecimal maxPrice, Long providerId);
    ArtefactResponseDTO getArtefactById(Long id);
    ArtefactResponseDTO updateArtefact(Long id, ArtefactRequestDTO dto);
    void deleteArtefact(Long id);
}
