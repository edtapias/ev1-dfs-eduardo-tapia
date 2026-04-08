package com.example.edu.ev1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.edu.ev1.model.Tarea;
import com.example.edu.ev1.service.TareaService;

@RestController
@RequestMapping("/api/v1/tareas")
public class TareaController {
    @Autowired
    private TareaService tareaService;

    @GetMapping
    public List<Tarea> listarTareas(){
        return tareaService.getTareas();
    }

    @PostMapping
    public Tarea agregarTarea(@RequestBody Tarea tarea) {
        return tareaService.guardarTarea(tarea);
    }

    @GetMapping("/buscar/{descripcion}")
    public Tarea buscarPorDescripcion(@PathVariable String descripcion){
        return tareaService.descripcionBuscar(descripcion);
    }

    @PutMapping("/{id}")
    public Tarea actualizarTarea(@PathVariable int id, @RequestBody Tarea tarea){
        return tareaService.guardarTarea(tarea);
    }

    @DeleteMapping("/{id}")
    public String eliminarTarea(@PathVariable int id){
        return tareaService.delete(id);
    }

}
