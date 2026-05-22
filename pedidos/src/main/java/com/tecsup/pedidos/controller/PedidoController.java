package com.tecsup.pedidos.controller;

import com.tecsup.pedidos.model.*;
import com.tecsup.pedidos.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService service;

    @GetMapping
    public List<Pedido> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Pedido obtener(@PathVariable Long id) { return service.obtener(id); }

    @PostMapping
    public ResponseEntity<Pedido> registrar(@RequestBody Map<String, Object> body) {
        Long clienteId = Long.valueOf(body.get("clienteId").toString());
        List<Map<String, Object>> items = (List<Map<String, Object>>) body.get("detalles");
        List<DetallePedido> detalles = items.stream().map(i -> {
            DetallePedido d = new DetallePedido();
            d.setCantidad(Integer.valueOf(i.get("cantidad").toString()));
            Producto p = new Producto();
            p.setId(Long.valueOf(i.get("productoId").toString()));
            d.setProducto(p);
            return d;
        }).toList();
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(clienteId, detalles));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}