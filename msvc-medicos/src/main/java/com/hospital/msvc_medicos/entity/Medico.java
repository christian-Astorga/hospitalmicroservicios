package com.hospital.msvc_medicos.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "medicos")
@Data
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "es obligatorio")
    private String nombre;

    @NotBlank(message = "es obligatorio")
    private String apellido;

    @NotBlank(message = "es obligatoria")
    private String especialidad;

    @NotBlank(message = "es obligatorio")
    @Column(unique = true)
    private String rut;
}