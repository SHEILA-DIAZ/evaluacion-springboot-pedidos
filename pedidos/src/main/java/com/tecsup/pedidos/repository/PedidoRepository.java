package com.tecsup.pedidos.repository;
import com.tecsup.pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PedidoRepository extends JpaRepository<Pedido, Long> {}