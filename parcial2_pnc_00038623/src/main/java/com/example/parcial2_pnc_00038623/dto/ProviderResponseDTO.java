package com.example.parcial2_pnc_00038623.dto;


import com.example.parcial2_pnc_00038623.enums.MagicType;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ProviderResponseDTO {
    private Long id;
    private String name;
    private MagicType type;
}
