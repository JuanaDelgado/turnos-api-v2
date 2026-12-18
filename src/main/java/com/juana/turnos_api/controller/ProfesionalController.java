package com.juana.turnos_api.controller;

import com.juana.turnos_api.model.Profesional;
import com.juana.turnos_api.service.ProfesionalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/profesionales")
@RequiredArgsConstructor
public class ProfesionalController {

    private final ProfesionalService profesionalService;

    @GetMapping
    public List<Profesional> listar() {
        return profesionalService.listar();
    }

    @GetMapping("/{id}")
    public Profesional buscarPorId(@PathVariable Long id) {
        return profesionalService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Profesional> crear(@Valid @RequestBody Profesional profesional) {
        return ResponseEntity.status(HttpStatus.CREATED).body(profesionalService.crear(profesional));
    }

    @PutMapping("/{id}")
    public Profesional actualizar(@PathVariable Long id, @Valid @RequestBody Profesional datosNuevos) {
        return profesionalService.actualizar(id, datosNuevos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        profesionalService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
