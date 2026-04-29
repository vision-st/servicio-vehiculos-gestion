package com.duoc.vehiculos.api.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La marca es obligatoria")
    private String marca;

    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;

    @Min(value = 1900, message = "Año no válido")
    private int anio;

    @Column(unique = true)
    @Pattern(regexp = "^[A-Z]{2}[0-9]{4}$", message = "Formato de patente inválido (ej: AA1234)")
    private String patente;
}