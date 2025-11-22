package com.tallerparcial.tallerparcial.Repository;

import com.tallerparcial.tallerparcial.model.CarritoDeCompras;
import com.tallerparcial.tallerparcial.model.Usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarritoDeComprasRepository extends JpaRepository<CarritoDeCompras, Long> {

   
    
    Optional<CarritoDeCompras> findByIdCarritoAndUsuario_IdUsuario(Long idCarrito, Long idUsuario);
    Optional<CarritoDeCompras> findByUsuario(Usuario usuario);

}