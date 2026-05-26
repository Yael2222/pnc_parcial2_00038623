package com.example.parcial2_pnc_00038623.exception;

public class ProviderHasArtefactsException extends RuntimeException {
    public ProviderHasArtefactsException(Long id) {
        super("El proveedor con id " + id +
                " tiene artículos disponibles y no puede ser eliminado");
    }
}
