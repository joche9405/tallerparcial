package com.tallerparcial.tallerparcial.controller;

import com.tallerparcial.tallerparcial.model.Producto;
import com.tallerparcial.tallerparcial.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

   
    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos(
            @RequestParam(name = "stockMin", required = false) Integer stockMin) {
        
        List<Producto> productos = productoService.listarProductos(stockMin);
        
        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(productos);
    }
}