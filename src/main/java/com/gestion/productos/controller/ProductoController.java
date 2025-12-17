package com.gestion.productos.controller;

import com.gestion.productos.exception.ResourceNotFoundException;
import com.gestion.productos.model.Producto;
import com.gestion.productos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000/")
@RestController
@RequestMapping("/api/v1")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/producto")
    public List<Producto> ListarProducto(){
        return productoRepository.findAll();
    }

    @PostMapping("/producto")
    public Producto guardarProducto(@RequestBody Producto producto){
        return productoRepository.save(producto);
    }

    @GetMapping("/producto/{id}")
    public ResponseEntity<Producto> listarProductoPorID(@PathVariable Long id){
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto Inexistente"));
        return ResponseEntity.ok(producto);
    }

    @PutMapping("/producto/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto productoRequest){
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto Inexistente"));

        producto.setNombre(productoRequest.getNombre());
        producto.setDescripcion(productoRequest.getDescripcion());
        producto.setPrecio(productoRequest.getPrecio());
        producto.setCantidad_stock(productoRequest.getCantidad_stock());

        Producto productoActualizado = productoRepository.save(producto);

        return ResponseEntity.ok(productoActualizado);
    }

    @DeleteMapping("/producto/{id}")
    public ResponseEntity<Map<String, Boolean>> eliminarProducto(@PathVariable Long id){
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto Inexistente"));

        productoRepository.delete(producto);
        Map<String,Boolean> response = new HashMap<>();
        response.put("deleted",Boolean.TRUE);

        return ResponseEntity.ok(response);
    }
}
