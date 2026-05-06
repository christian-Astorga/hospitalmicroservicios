package com.hospital.msvc_atenciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AtencionDto {

    @NotBlank(message = "El diagnóstico no puede estar vacío")
    private String diagnostico;

    @NotNull(message = "El ID del paciente es obligatorio")
    private Long pacienteId;

    @NotNull(message = "El ID del médico es obligatorio")
    private Long medicoId;
}