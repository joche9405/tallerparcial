package com.tallerparcial.tallerparcial.controller;

import com.tallerparcial.tallerparcial.dto.CarritoRequest;
import com.tallerparcial.tallerparcial.model.CarritoDeCompras;
import com.tallerparcial.tallerparcial.model.Usuario;
import com.tallerparcial.tallerparcial.Repository.UsuarioRepository;
import com.tallerparcial.tallerparcial.service.CarritoService;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {

    private final CarritoService carritoService;
    private final UsuarioRepository usuarioRepository;

    public CarritoController(CarritoService carritoService, UsuarioRepository usuarioRepository) {
        this.carritoService = carritoService;
        this.usuarioRepository = usuarioRepository;
    }

  
    @PostMapping
    public ResponseEntity<CarritoDeCompras> crearCarrito(@RequestBody CarritoRequest request) {
        
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String correoElectronico = authentication.getName(); 
        
        Usuario usuario = usuarioRepository.findByCorreoElectronico(correoElectronico)
                .orElseThrow(() -> new IllegalStateException("Usuario autenticado no encontrado en BD."));
        
        CarritoDeCompras carritoActualizado = carritoService.crearOActualizarCarrito(
                usuario, 
                request.idProductos()
        );

        return ResponseEntity.ok(carritoActualizado);
    }
    
 
    @GetMapping("/{idCarrito}")
    public ResponseEntity<CarritoDeCompras> listarCarrito(@PathVariable Long idCarrito) {
        
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String correoElectronico = authentication.getName(); 
        
        Usuario usuario = usuarioRepository.findByCorreoElectronico(correoElectronico)
                .orElseThrow(() -> new IllegalStateException("Usuario autenticado no encontrado en BD."));
        
        Long idUsuario = usuario.getIdUsuario();
        
        Optional<CarritoDeCompras> carritoOpt = carritoService.listarCarritoPorUsuario(idCarrito, idUsuario);
        
        if (carritoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(carritoOpt.get());
    }
}
