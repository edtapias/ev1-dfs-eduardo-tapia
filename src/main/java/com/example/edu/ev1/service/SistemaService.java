package com.example.edu.ev1.service;

import org.springframework.stereotype.Service;

import com.example.edu.ev1.DTO.SistemaRequestDTO;
import com.example.edu.ev1.DTO.SistemaResponseDTO;

@Service
public interface SistemaService {
    SistemaResponseDTO crearUsuario(SistemaRequestDTO requestDTO);

    void eliminarUsuario();
}
