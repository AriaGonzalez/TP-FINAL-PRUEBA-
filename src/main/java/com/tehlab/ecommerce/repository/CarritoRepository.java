package com.tehlab.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tehlab.ecommerce.model.Carrito;

public interface CarritoRepository extends JpaRepository<Carrito, Integer> {
    
}
