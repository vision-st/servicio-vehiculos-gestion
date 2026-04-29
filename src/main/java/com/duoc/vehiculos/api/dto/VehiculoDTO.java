package com.duoc.vehiculos.api.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class VehiculoDTO {
    private Long id;

    @NotBlank(message = "La marca no puede estar vacía")
    private String marca;

    @NotBlank(message = "El modelo no puede estar vacío")
    private String modelo;

    @Min(value = 1900, message = "El año debe ser superior a 1900")
    @Max(value = 2027, message = "Año fuera de rango")
    private int anio;

    @Pattern(regexp = "^[A-Z]{2}[0-9]{4}$", message = "Formato de patente debe ser AA1234")
    private String patente;
}