package com.juana.turnos_api.service;

import com.juana.turnos_api.exception.RecursoNoEncontradoException;
import com.juana.turnos_api.model.Cliente;
import com.juana.turnos_api.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el cliente con id " + id));
    }

    public Cliente crear(Cliente cliente) {
        cliente.setId(null);
        return clienteRepository.save(cliente);
    }

    public Cliente actualizar(Long id, Cliente datosNuevos) {
        Cliente encontrado = buscarPorId(id);
        encontrado.setNombre(datosNuevos.getNombre());
        encontrado.setEmail(datosNuevos.getEmail());
        encontrado.setTelefono(datosNuevos.getTelefono());
        return clienteRepository.save(encontrado);

    }

    public void eliminar(Long id) {
        Cliente existente = buscarPorId(id);
        clienteRepository.delete(existente);
    }
}
