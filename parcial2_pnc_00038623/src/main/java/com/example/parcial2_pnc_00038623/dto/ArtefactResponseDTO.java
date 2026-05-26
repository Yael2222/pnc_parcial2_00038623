package com.example.parcial2_pnc_00038623.dto;


import com.example.parcial2_pnc_00038623.enums.MagicType;
import lombok.*;
import java.math.BigDecimal;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ArtefactResponseDTO {
    private Long id;
    private String name;
    private MagicType type;
    private BigDecimal price;
    private ProviderResponseDTO provider;
}
