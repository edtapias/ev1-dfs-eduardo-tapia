package com.example.edu.ev1.DTO;

import com.example.edu.ev1.model.Rol;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SistemaResponseDTO {
    
    private Long id;
    private String descripcion;
    private String emailResponsable;
    private Rol rol;
    private String prioridad;
    private String fechaRegistro;
    private String ultimaActualizacion;
}
