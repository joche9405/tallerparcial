package com.tallerparcial.tallerparcial.Repository;

import com.tallerparcial.tallerparcial.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

  
    List<Producto> findByStockLessThan(int stockLimit);
    List<Producto> findAllByIdIn(List<Long> ids);
   }
