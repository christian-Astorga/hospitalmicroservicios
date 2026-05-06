package com.hospital.msvc_atenciones.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "atenciones")
@Data
public class Atencion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String diagnostico;
    private LocalDateTime fecha;

    // Guardamos los IDs de los otros microservicios
    private Long pacienteId;
    private Long medicoId;
}