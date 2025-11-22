package com.tallerparcial.tallerparcial.service;

import com.tallerparcial.tallerparcial.model.Comentarios;
import com.tallerparcial.tallerparcial.Repository.ComentariosRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ComentariosService {

    private final ComentariosRepository comentariosRepository;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public ComentariosService(ComentariosRepository comentariosRepository) {
        this.comentariosRepository = comentariosRepository;
    }

   
    public List<Comentarios> listarComentarios(String fechaDesde) {
        
        if (fechaDesde == null || fechaDesde.trim().isEmpty()) {
            return comentariosRepository.findAll();
        }
        
        try {
            LocalDate fecha = LocalDate.parse(fechaDesde, DATE_FORMATTER);
            
            return comentariosRepository.findByFechaGreaterThanEqual(fecha);
            
        } catch (Exception e) {
            System.err.println("ERROR en ComentariosService al parsear la fecha: " + fechaDesde);
            e.printStackTrace();
            throw new IllegalArgumentException("Formato de fecha no válido. Use el formato YYYY-MM-DD.");
        }
    }
}