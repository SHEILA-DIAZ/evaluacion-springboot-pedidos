package com.tecsup.pedidos.service;

import com.tecsup.pedidos.exception.ResourceNotFoundException;
import com.tecsup.pedidos.model.Categoria;
import com.tecsup.pedidos.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository repo;

    public List<Categoria> listar() { return repo.findAll(); }

    public Categoria obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));
    }

    public Categoria guardar(Categoria c) { return repo.save(c); }

    public Categoria actualizar(Long id, Categoria c) {
        Categoria existente = obtener(id);
        existente.setNombre(c.getNombre());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        obtener(id);
        repo.deleteById(id);
    }
}