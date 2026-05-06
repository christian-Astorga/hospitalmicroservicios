package com.hospital.msvc_atenciones.repository;

import com.hospital.msvc_atenciones.entity.Atencion;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtencionRepository extends CrudRepository<Atencion, Long> {
    // Hereda todos los métodos: save(), findAll(), findById(), deleteById()
}