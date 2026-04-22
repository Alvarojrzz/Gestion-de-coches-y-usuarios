package com.nttdata.cocheshexagonal.domain.model;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class Car {

    private Long id;
    private String name;
    private String model;
    private String color;

    // Constructor para crear un coche válido
    public Car(String name, String model, String color) {
        validate(name, model, color);
        this.name = name;
        this.model = model;
        this.color = color;
    }

    // Constructor completo
    public Car(Long id, String name, String model, String color) {
        validate(name, model, color);
        this.id = id;
        this.name = name;
        this.model = model;
        this.color = color;
    }

    // MÉTODOS DE NEGOCIO

    public void changeColor(String newColor) {
        if (newColor == null || newColor.isBlank()) {
            throw new IllegalArgumentException("Color cannot be empty");
        }
        this.color = newColor;
    }

    public void rename(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = newName;
    }

    public void updateModel(String newModel) {
        if (newModel == null || newModel.isBlank()) {
            throw new IllegalArgumentException("Model cannot be empty");
        }
        this.model = newModel;
    }

    // VALIDACIÓN INTERNA

    private void validate(String name, String model, String color) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model cannot be empty");
        }
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("Color cannot be empty");
        }
    }
}