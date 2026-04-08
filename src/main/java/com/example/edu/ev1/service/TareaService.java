package com.example.edu.ev1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.edu.ev1.model.Tarea;
import com.example.edu.ev1.repository.TareaRepository;

@Service
public class TareaService {

    @Autowired
    private TareaRepository tareaRepository;

    public List<Tarea> getTareas(){
        return tareaRepository.consultarTareas();
    }

    public Tarea guardarTarea(Tarea tarea){
        return tareaRepository.guardar(tarea);
    }

    public Tarea descripcionBuscar(String descripcion){
        return tareaRepository.buscarPorDescripcion(descripcion);
    }

    public Tarea updateTarea(Tarea tarea){
        return tareaRepository.actualizar(tarea);
    }

    public String delete(int id){
        tareaRepository.eliminar(id);
        return "categoria eliminada";
    }
}
