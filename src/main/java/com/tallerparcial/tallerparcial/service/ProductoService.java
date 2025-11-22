package com.tallerparcial.tallerparcial.service;

import com.tallerparcial.tallerparcial.Repository.ProductoRepository;
import com.tallerparcial.tallerparcial.model.Producto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

   
    public List<Producto> listarProductos(Integer stockLimit) {
        if (stockLimit != null && stockLimit > 0) {
            return productoRepository.findByStockLessThan(stockLimit);
        }
        return productoRepository.findAll();
    }
}