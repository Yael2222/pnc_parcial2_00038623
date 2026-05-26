package com.example.parcial2_pnc_00038623.exception;


public class DuplicateNameException extends RuntimeException {
    public DuplicateNameException(String entity, String name) {
        super("Ya existe " + entity + " con el nombre: " + name);
    }
}
