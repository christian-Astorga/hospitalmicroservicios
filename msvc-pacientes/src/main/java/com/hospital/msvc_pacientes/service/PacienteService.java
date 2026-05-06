package com.hospital.msvc_pacientes.service;

import com.hospital.msvc_pacientes.entity.Paciente;
import com.hospital.msvc_pacientes.repository.PacienteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PacienteService {
    private static final Logger log = LoggerFactory.getLogger(PacienteService.class);

    @Autowired
    private PacienteRepository repository;

    public List<Paciente> listarTodos() {
        log.info("Consultando lista completa de pacientes");
        return repository.findAll();
    }

    public Paciente guardar(Paciente paciente) {
        log.info("Registrando nuevo paciente con RUT: {}", paciente.getRut());
        return repository.save(paciente);
    }
}