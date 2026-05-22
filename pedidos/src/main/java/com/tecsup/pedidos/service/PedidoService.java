package com.tecsup.pedidos.service;

import com.tecsup.pedidos.exception.*;
import com.tecsup.pedidos.model.*;
import com.tecsup.pedidos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service @RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;
    private final ProductoRepository productoRepo;

    public List<Pedido> listar() { return pedidoRepo.findAll(); }

    public Pedido obtener(Long id) {
        return pedidoRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));
    }

    @Transactional
    public Pedido registrar(Long clienteId, List<DetallePedido> detalles) {

        if(clienteId == null){
            throw new IllegalArgumentException("El pedido debe tener cliente");
        }

        if (detalles == null || detalles.isEmpty())
            throw new IllegalArgumentException("El pedido debe tener al menos un producto");

        Cliente cliente = clienteRepo.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFecha(LocalDate.now());

        double total = 0;
        for (DetallePedido d : detalles) {
            Producto p = productoRepo.findById(d.getProducto().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

            if (p.getStock() < d.getCantidad())
                throw new StockInsuficienteException("Stock insuficiente para: " + p.getNombre());

            p.setStock(p.getStock() - d.getCantidad());
            productoRepo.save(p);

            double subtotal = p.getPrecio() * d.getCantidad();
            d.setSubtotal(subtotal);
            d.setProducto(p);
            d.setPedido(pedido);
            total += subtotal;
        }

        pedido.setTotal(total);
        pedido.setDetalles(detalles);
        return pedidoRepo.save(pedido);
    }

    public void eliminar(Long id) {
        obtener(id);
        pedidoRepo.deleteById(id);
    }
}