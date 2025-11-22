package com.tallerparcial.tallerparcial.Repository;

import com.tallerparcial.tallerparcial.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}