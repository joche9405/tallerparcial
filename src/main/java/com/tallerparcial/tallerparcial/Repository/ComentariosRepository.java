package com.tallerparcial.tallerparcial.Repository;

import com.tallerparcial.tallerparcial.model.Comentarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate; // O java.util.Date si usas Date

import java.util.List;

@Repository
public interface ComentariosRepository extends JpaRepository<Comentarios, Long> {

    List<Comentarios> findByFechaGreaterThanEqual(LocalDate fechaDesde);
    
    List<Comentarios> findAll(); 
}