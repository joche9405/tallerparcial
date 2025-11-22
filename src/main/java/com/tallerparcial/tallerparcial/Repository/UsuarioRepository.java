package com.tallerparcial.tallerparcial.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tallerparcial.tallerparcial.model.Usuario;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

 


    Optional<Usuario> findByCorreoElectronico(String correoElectronico);
}