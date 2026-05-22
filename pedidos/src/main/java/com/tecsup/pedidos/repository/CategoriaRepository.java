package com.tecsup.pedidos.repository;
import com.tecsup.pedidos.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}