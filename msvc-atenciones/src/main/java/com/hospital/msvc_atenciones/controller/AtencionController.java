package com.hospital.msvc_atenciones.controller;

import com.hospital.msvc_atenciones.entity.Atencion;
import com.hospital.msvc_atenciones.service.AtencionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atenciones")
public class AtencionController {

    @Autowired
    private AtencionService service;

    @GetMapping
    public List<Atencion> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Atencion atencion) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(atencion));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}