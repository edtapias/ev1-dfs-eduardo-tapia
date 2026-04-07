package com.example.edu.ev1.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.edu.ev1.model.Rol;
import com.example.edu.ev1.model.Sistema;

@Repository
public interface SistemaRepository extends JpaRepository<Sistema, Long>{

    Optional<Sistema> findByResponsable(String responsable);

    Optional<Sistema> findById(Long id);

    List<Sistema> findByPrioridad(String prioridad);

    Long countByRol(Rol rol);

    


}
