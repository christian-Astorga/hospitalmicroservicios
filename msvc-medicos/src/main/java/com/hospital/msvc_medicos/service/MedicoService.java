package com.hospital.msvc_medicos.service;

import com.hospital.msvc_medicos.dto.MedicoDto;
import com.hospital.msvc_medicos.entity.Medico;
import com.hospital.msvc_medicos.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicoService {
    @Autowired
    private MedicoRepository repository;

    public List<Medico> listarTodos() {
        return (List<Medico>) repository.findAll();
    }

    public Medico guardar(MedicoDto dto) {
        Medico medico = new Medico();
        medico.setNombre(dto.getNombre());
        medico.setApellido(dto.getApellido());
        medico.setEspecialidad(dto.getEspecialidad());
        medico.setRut(dto.getRut());
        return repository.save(medico);
    }
}