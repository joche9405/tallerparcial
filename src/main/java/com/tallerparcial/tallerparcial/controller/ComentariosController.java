package com.tallerparcial.tallerparcial.controller;

import com.tallerparcial.tallerparcial.model.Comentarios;
import com.tallerparcial.tallerparcial.service.ComentariosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/comentarios")
public class ComentariosController {

    private final ComentariosService comentariosService;

    public ComentariosController(ComentariosService comentariosService) {
        this.comentariosService = comentariosService;
    }

    
    @GetMapping
    public ResponseEntity<List<Comentarios>> listarComentarios(
            @RequestParam(required = false) String fechaDesde) {
        
        List<Comentarios> comentarios = comentariosService.listarComentarios(fechaDesde);
        
        if (comentarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(comentarios);
    }
}