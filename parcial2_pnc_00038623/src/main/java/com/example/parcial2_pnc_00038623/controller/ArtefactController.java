package com.example.parcial2_pnc_00038623.controller;

import com.example.parcial2_pnc_00038623.dto.ArtefactRequestDTO;
import com.example.parcial2_pnc_00038623.dto.ArtefactResponseDTO;
import com.example.parcial2_pnc_00038623.enums.MagicType;
import com.example.parcial2_pnc_00038623.service.ArtefactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/artefacts")
@RequiredArgsConstructor
public class ArtefactController {

    private final ArtefactService artefactService;

    @PostMapping
    public ResponseEntity<ArtefactResponseDTO> create(
            @Valid @RequestBody ArtefactRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(artefactService.createArtefact(dto));
    }

    @GetMapping
    public ResponseEntity<List<ArtefactResponseDTO>> getAll(
            @RequestParam(required = false) MagicType category,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Long provider) {
        return ResponseEntity.ok(
                artefactService.getAllArtefacts(category, maxPrice, provider));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArtefactResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(artefactService.getArtefactById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArtefactResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody ArtefactRequestDTO dto) {
        return ResponseEntity.ok(artefactService.updateArtefact(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        artefactService.deleteArtefact(id);
        return ResponseEntity.noContent().build();
    }
}
