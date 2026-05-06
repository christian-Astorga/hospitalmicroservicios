package com.hospital.msvc_atenciones.service;

import com.hospital.msvc_atenciones.entity.Atencion;
import com.hospital.msvc_atenciones.repository.AtencionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class AtencionService {

    @Autowired
    private AtencionRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Atencion> listarTodos() {
        return (List<Atencion>) repository.findAll();
    }

    public Atencion guardar(Atencion atencion) {
        log.info("Validando existencia de Paciente ID: {} y Medico ID: {}", atencion.getPacienteId(), atencion.getMedicoId());

        try {
            // Validar Paciente (Puerto 8001)
            restTemplate.getForObject("http://localhost:8001/api/pacientes/" + atencion.getPacienteId(), Object.class);

            // Validar Medico (Puerto 8002)
            restTemplate.getForObject("http://localhost:8002/api/medicos/" + atencion.getMedicoId(), Object.class);

            atencion.setFecha(LocalDateTime.now());
            log.info("Validación exitosa. Guardando atención...");
            return repository.save(atencion);

        } catch (Exception e) {
            log.error("Error: El paciente o el médico no existen en sus respectivos microservicios.");
            throw new RuntimeException("No se puede crear la atención: Paciente o Médico no encontrados");
        }
    }
}