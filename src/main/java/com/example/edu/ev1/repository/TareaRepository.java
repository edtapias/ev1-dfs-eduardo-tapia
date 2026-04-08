package com.example.edu.ev1.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.edu.ev1.model.Tarea;

import lombok.AllArgsConstructor;


@AllArgsConstructor

@Repository
public class TareaRepository {
    private List<Tarea> listaTareas = new ArrayList<>();

    public TareaRepository() {
            listaTareas.add(new Tarea(1, "Diseñar la base de datos", "COMPLETADA", "ALTA", "Juan Perez", "2024-05-01"));
            listaTareas.add(new Tarea(2, "Crear la API REST", "EN_PROGRESO", "ALTA", "Maria Lopez", "2024-05-05"));
            listaTareas.add(new Tarea(3, "Configurar seguridad", "PENDIENTE", "MEDIA", "Carlos Diaz", "2024-05-10"));
            listaTareas.add(new Tarea(4, "Pruebas", "PENDIENTE", "BAJA", "Ana Silva", "2024-05-12"));
        }

        public List<Tarea> consultarTareas(){
            return listaTareas;
        }

        public Tarea guardar(Tarea tarea){
            listaTareas.add(tarea);
            return tarea;
        }

    public Tarea buscarPorDescripcion(String descripcion) {
        for(Tarea t : listaTareas) {
            if(t.getDescripcion().equalsIgnoreCase(descripcion)){
                return t;
            }
        }
        return null;
    } 

    public Tarea actualizar(Tarea tarea) {
        int idPosicion = 0;

        for (int i = 0; i < listaTareas.size(); i++) {
            if (listaTareas.get(i).getId() == tarea.getId()) {
                idPosicion = i;
            }
        }

        listaTareas.set(idPosicion, tarea);
        return tarea;
    }

    public void eliminar(int id) {
        listaTareas.removeIf(t -> t.getId() == id);
    }


}
