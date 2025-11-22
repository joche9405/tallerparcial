package com.tallerparcial.tallerparcial.service;

import com.tallerparcial.tallerparcial.model.CarritoDeCompras;
import com.tallerparcial.tallerparcial.model.Producto;
import com.tallerparcial.tallerparcial.model.Usuario;
import com.tallerparcial.tallerparcial.Repository.CarritoDeComprasRepository;
import com.tallerparcial.tallerparcial.Repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CarritoService {

    private static final double TASA_IMPUESTO = 0.16; 

    private final CarritoDeComprasRepository carritoRepository;
    private final ProductoRepository productoRepository;

    public CarritoService(CarritoDeComprasRepository carritoRepository, ProductoRepository productoRepository) {
        this.carritoRepository = carritoRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional 
    public CarritoDeCompras crearOActualizarCarrito(Usuario usuario, List<Long> idProductos) {
        
  
        CarritoDeCompras carrito = usuario.getCarritoDeCompras();
        if (carrito == null) {
            carrito = new CarritoDeCompras();
            carrito.setUsuario(usuario);
        }
        
        double nuevoSubtotal = carrito.getSubtotal();
        
        for (Long idProducto : idProductos) {
            Optional<Producto> productoOpt = productoRepository.findById(idProducto);
            
            if (productoOpt.isPresent()) {
                Producto producto = productoOpt.get();
                
                if (producto.getStock() >= 1) { 
                    
                    producto.setStock(producto.getStock() - 1);
                    productoRepository.save(producto);
                    
                    carrito.addProducto(producto);
                    
                    nuevoSubtotal += producto.getPrecio();
                    
                } else {
                    System.err.println("Advertencia: Stock insuficiente para el producto ID " + idProducto);
                }
            }
        }
        
        carrito.setSubtotal(nuevoSubtotal);
        double impuestos = nuevoSubtotal * TASA_IMPUESTO;
        carrito.setImpuestos(impuestos);
        
        return carritoRepository.save(carrito);
    }
    
   
    public Optional<CarritoDeCompras> listarCarritoPorUsuario(Long idCarrito, Long idUsuario) {
        return carritoRepository.findByIdCarritoAndUsuario_IdUsuario(idCarrito, idUsuario);
    }
}