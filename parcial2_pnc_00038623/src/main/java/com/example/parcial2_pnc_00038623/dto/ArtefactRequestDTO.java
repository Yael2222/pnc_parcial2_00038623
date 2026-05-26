package com.example.parcial2_pnc_00038623.dto;


import com.example.parcial2_pnc_00038623.enums.MagicType;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class ArtefactRequestDTO {

    @NotBlank(message = "El nombre del articulo es requerido")
    private String name;

    @NotNull(message = "El tipo del artefacto es requerido")
    private MagicType type;

    @NotNull(message = "El precio es requerido")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    private BigDecimal price;

    @NotNull(message = "El id del proveedor es requerido")
    private Long providerId;
}
