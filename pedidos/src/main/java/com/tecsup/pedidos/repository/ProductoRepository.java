package com.tecsup.pedidos.repository;
import com.tecsup.pedidos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductoRepository extends JpaRepository<Producto, Long> {}