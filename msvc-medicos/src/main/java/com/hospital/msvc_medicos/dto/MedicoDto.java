package com.hospital.msvc_medicos.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MedicoDto {
    @NotBlank(message = "es obligatorio")
    private String nombre;

    @NotBlank(message = "es obligatorio")
    private String apellido;

    @NotBlank(message = "es obligatoria")
    private String especialidad;

    @NotBlank(message = "es obligatorio")
    private String rut;
}