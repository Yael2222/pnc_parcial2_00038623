package com.example.parcial2_pnc_00038623.service;

import com.example.parcial2_pnc_00038623.dto.ArtefactRequestDTO;
import com.example.parcial2_pnc_00038623.dto.ArtefactResponseDTO;
import com.example.parcial2_pnc_00038623.dto.ProviderResponseDTO;
import com.example.parcial2_pnc_00038623.entity.MagicArticle;
import com.example.parcial2_pnc_00038623.entity.MagicProvider;
import com.example.parcial2_pnc_00038623.enums.MagicType;
import com.example.parcial2_pnc_00038623.exception.BusinessRuleException;
import com.example.parcial2_pnc_00038623.exception.DuplicateNameException;
import com.example.parcial2_pnc_00038623.exception.EntityNotFoundException;
import com.example.parcial2_pnc_00038623.repository.ArtefactRepository;
import com.example.parcial2_pnc_00038623.repository.ProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtefactServiceImpl implements ArtefactService {

    private final ArtefactRepository artefactRepository;
    private final ProviderRepository providerRepository;

    private ArtefactResponseDTO toDTO(MagicArticle a) {
        return ArtefactResponseDTO.builder()
                .id(a.getId())
                .name(a.getName())
                .type(a.getType())
                .price(a.getPrice())
                .provider(ProviderResponseDTO.builder()
                        .id(a.getProvider().getId())
                        .name(a.getProvider().getName())
                        .type(a.getProvider().getType())
                        .build())
                .build();
    }

    private void checkDuplicateName(String name, Long excludeId) {
        artefactRepository.findByNameIgnoreCase(name).ifPresent(existing -> {
            if (!existing.getId().equals(excludeId)) {
                throw new DuplicateNameException("un artículo", name);
            }
        });
    }

    private MagicProvider validateProvider(Long providerId, MagicType articleType) {
        MagicProvider provider = providerRepository.findById(providerId)
                .orElseThrow(() -> new EntityNotFoundException("Proveedor", providerId));

        if (provider.getType() != articleType) {
            throw new BusinessRuleException(
                    "El proveedor '" + provider.getName() + "' es de tipo " + provider.getType() +
                            " y no puede abastecer artículos de tipo " + articleType);
        }

        return provider;
    }

    @Override
    public ArtefactResponseDTO createArtefact(ArtefactRequestDTO dto) {
        checkDuplicateName(dto.getName(), -1L);

        MagicProvider provider = validateProvider(dto.getProviderId(), dto.getType());

        MagicArticle article = MagicArticle.builder()
                .name(dto.getName().trim())
                .type(dto.getType())
                .price(dto.getPrice())
                .provider(provider)
                .build();

        return toDTO(artefactRepository.save(article));
    }

    @Override
    public List<ArtefactResponseDTO> getAllArtefacts(
            MagicType category, BigDecimal maxPrice, Long providerId) {
        return artefactRepository
                .findWithFilters(category, maxPrice, providerId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public ArtefactResponseDTO getArtefactById(Long id) {
        return toDTO(artefactRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Artículo", id)));
    }

    @Override
    public ArtefactResponseDTO updateArtefact(Long id, ArtefactRequestDTO dto) {
        MagicArticle article = artefactRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Artículo", id));

        checkDuplicateName(dto.getName(), id);

        MagicProvider provider = validateProvider(dto.getProviderId(), dto.getType());

        article.setName(dto.getName().trim());
        article.setType(dto.getType());
        article.setPrice(dto.getPrice());
        article.setProvider(provider);

        return toDTO(artefactRepository.save(article));
    }

    @Override
    public void deleteArtefact(Long id) {
        MagicArticle article = artefactRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Artículo", id));
        artefactRepository.delete(article);
    }
}
