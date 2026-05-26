package com.example.parcial2_pnc_00038623.dto;


import com.example.parcial2_pnc_00038623.enums.MagicType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class ProviderRequestDTO {

    @NotBlank(message = "El nombre del proveedor es requerido")
    private String name;

    @NotNull(message = "El tipo es requerido")
    private MagicType type;
}
