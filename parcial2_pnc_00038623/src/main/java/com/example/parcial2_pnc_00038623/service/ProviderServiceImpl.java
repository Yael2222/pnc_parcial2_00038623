package com.example.parcial2_pnc_00038623.service;

import com.example.parcial2_pnc_00038623.dto.ProviderRequestDTO;
import com.example.parcial2_pnc_00038623.dto.ProviderResponseDTO;
import com.example.parcial2_pnc_00038623.entity.MagicProvider;
import com.example.parcial2_pnc_00038623.exception.DuplicateNameException;
import com.example.parcial2_pnc_00038623.exception.EntityNotFoundException;
import com.example.parcial2_pnc_00038623.exception.ProviderHasArtefactsException;
import com.example.parcial2_pnc_00038623.repository.ArtefactRepository;
import com.example.parcial2_pnc_00038623.repository.ProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepository providerRepository;
    private final ArtefactRepository artefactRepository;

    private ProviderResponseDTO toDTO(MagicProvider p) {
        return ProviderResponseDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .type(p.getType())
                .build();
    }

    private void checkDuplicateName(String name, Long excludeId) {
        providerRepository.findByNameIgnoreCase(name).ifPresent(existing -> {
            if (!existing.getId().equals(excludeId)) {
                throw new DuplicateNameException("un proveedor", name);
            }
        });
    }

    @Override
    public ProviderResponseDTO createProvider(ProviderRequestDTO dto) {
        checkDuplicateName(dto.getName(), -1L);

        MagicProvider provider = MagicProvider.builder()
                .name(dto.getName().trim())
                .type(dto.getType())
                .build();

        return toDTO(providerRepository.save(provider));
    }

    @Override
    public ProviderResponseDTO getProviderById(Long id) {
        return toDTO(providerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Proveedor", id)));
    }

    @Override
    public List<ProviderResponseDTO> getAllProviders() {
        return providerRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public ProviderResponseDTO updateProvider(Long id, ProviderRequestDTO dto) {
        MagicProvider provider = providerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("proveedor", id));

        checkDuplicateName(dto.getName(), id);

        provider.setName(dto.getName().trim());
        provider.setType(dto.getType());

        return toDTO(providerRepository.save(provider));
    }

    @Override
    public void deleteProvider(Long id) {
        MagicProvider provider = providerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Proveedor", id));

        if (artefactRepository.existsByProviderId(id)) {
            throw new ProviderHasArtefactsException(id);
        }

        providerRepository.delete(provider);
    }
}
