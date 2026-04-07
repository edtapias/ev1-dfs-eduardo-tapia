package com.example.edu.ev1.model;


import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Table
@NoArgsConstructor
@AllArgsConstructor
public class Sistema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String descripcion;

    @Column
    private String estadoTarea;

    @Column
    private String prioridad;

    
    @Column
    private String responsable;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol = Rol.USER;

    @Column
    private String emailResponsable;

    @Column
    private String password;


    @Column(updatable = false)
    private LocalDate fechaRegistro;

    @Column
    private LocalDateTime ultimaActualizacion;

    @PrePersist
    protected void onCreate(){
        this.fechaRegistro = LocalDate.now();
        this.ultimaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate(){
        this.ultimaActualizacion = LocalDateTime.now();
    }
}
