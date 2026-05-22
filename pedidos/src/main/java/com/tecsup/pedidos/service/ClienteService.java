package com.tecsup.pedidos.service;

import com.tecsup.pedidos.exception.ResourceNotFoundException;
import com.tecsup.pedidos.model.Cliente;
import com.tecsup.pedidos.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository repo;

    public List<Cliente> listar() { return repo.findAll(); }

    public Cliente obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
    }

    public Cliente guardar(Cliente c) {

        if(repo.existsByCorreo(c.getCorreo())){
            throw new RuntimeException("El correo ya existe");
        }

        return repo.save(c);
    }

    public Cliente actualizar(Long id, Cliente c) {
        Cliente existente = obtener(id);
        existente.setNombres(c.getNombres());
        existente.setApellidos(c.getApellidos());
        existente.setCorreo(c.getCorreo());
        existente.setTelefono(c.getTelefono());
        existente.setDireccion(c.getDireccion());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        obtener(id);
        repo.deleteById(id);
    }
}