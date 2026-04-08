package com.example.edu.ev1.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarea {
    
    @NotBlank
    private int id;

    @NotBlank(message = "Este campo no puede quedar vacio")
    private String descripcion;

    @NotBlank(message = "Este campo no puede quedar vacio")
    private String estado;

    @NotBlank(message = "Este campo no puede quedar vacio")
    private String prioridad;

    @NotBlank(message = "Este campo no puede quedar vacio")
    private String responsable;

    @NotBlank(message = "Este campo no puede quedar vacio")
    private String fecha_registro;
}
