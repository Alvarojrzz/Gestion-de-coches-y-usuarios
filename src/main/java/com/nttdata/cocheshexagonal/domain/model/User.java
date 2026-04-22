package com.nttdata.cocheshexagonal.domain.model;

import lombok.*;

@Getter
@ToString
public class User {

    private Long id;
    private String name;

    // Constructor para crear un coche válido
    public User(String name) {
        validate(name);
        this.name = name;
    }

    // Constructor completo
    public User(Long id, String name) {
        validate(name);
        this.id = id;
        this.name = name;
    }

    // MÉTODOS DE NEGOCIO

    public void rename(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = newName;
    }

    // VALIDACIÓN INTERNA

    private void validate(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
    }
}
