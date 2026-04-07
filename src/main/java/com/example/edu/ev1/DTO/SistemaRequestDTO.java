package com.example.edu.ev1.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class SistemaRequestDTO {
    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 500, message = "El máximo de caracteres es 500")
    private String descripcion;

    @NotBlank(message = "La tarea debe tener un estado")
    private String estadoTarea;
    
    @NotBlank(message = "Debe tener prioridad")
    private String prioridad;

    @NotBlank(message = "Responsable obligatorio")
    private String responsable;

    

}
