package com.hospital.msvc_medicos.repository;

import com.hospital.msvc_medicos.entity.Medico;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicoRepository extends CrudRepository<Medico, Long> {
}   