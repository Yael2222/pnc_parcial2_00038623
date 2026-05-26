package com.example.parcial2_pnc_00038623.exception;


public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String entity, Long id) {
        super(entity + " con id " + id + " no encontrado");
    }
}
