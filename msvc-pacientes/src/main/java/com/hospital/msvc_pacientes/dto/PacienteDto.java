package com.hospital.msvc_pacientes.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PacienteDto {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @NotBlank(message = "El RUT es obligatorio")
    @Pattern(regexp = "^[0-9]{7,8}-[0-9Kk]$")
    private String rut;

    @Email(message = "Formato de email inválido")
    private String email;
}