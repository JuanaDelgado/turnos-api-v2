package com.juana.turnos_api.service;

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

    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente crear(Cliente cliente) {
        cliente.setId(null);
        return clienteRepository.save(cliente);
    }

    public Optional<Cliente> actualizar(Long id, Cliente datosNuevos) {
        Optional<Cliente> encontrado = buscarPorId(id);
        if (encontrado.isEmpty()) {
            return Optional.empty();
        }
        Cliente cliente = encontrado.get();
        cliente.setNombre(datosNuevos.getNombre());
        cliente.setEmail(datosNuevos.getEmail());
        cliente.setTelefono(datosNuevos.getTelefono());
        return Optional.of(clienteRepository.save(cliente));

    }

    public boolean eliminar(Long id) {
        if (!clienteRepository.existsById(id)){
            return false;
        }
        clienteRepository.deleteById(id);
        return true;
    }
}
