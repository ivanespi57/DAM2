package com.XXX.api.repository;

import com.XXX.api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository
        extends JpaRepository<Producto, Long> {
            /*
                - findAll()
                - findById()
                - save(producto)
                - deleteById(id)
                - existById(id)
                - count() 
            */
}