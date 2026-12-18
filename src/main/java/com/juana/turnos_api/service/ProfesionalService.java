package com.juana.turnos_api.service;

import com.juana.turnos_api.exception.RecursoNoEncontradoException;
import com.juana.turnos_api.model.Profesional;
import com.juana.turnos_api.repository.ProfesionalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfesionalService {

    private final ProfesionalRepository profesionalRepository;

    public List<Profesional> listar() {
        return profesionalRepository.findAll();
    }

    public Profesional buscarPorId(Long id) {
        return profesionalRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existes el profesional con id " + id));
    }

    public Profesional crear(Profesional profesional) {
        profesional.setId(null);
        return profesionalRepository.save(profesional);
    }

    public Profesional actualizar(Long id, Profesional datosNuevos) {
        Profesional encontrado = buscarPorId(id);
        encontrado.setNombre(datosNuevos.getNombre());
        encontrado.setEspecialidad(datosNuevos.getEspecialidad());
        return profesionalRepository.save(encontrado);
    }

    public void eliminar(Long id) {
        Profesional existente = buscarPorId(id);
        profesionalRepository.delete(existente);
    }
}
