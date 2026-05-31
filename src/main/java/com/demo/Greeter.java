package com.demo;

public class Greeter {

    public String saludar(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        return "Hola, " + nombre + "!";
    }
}
