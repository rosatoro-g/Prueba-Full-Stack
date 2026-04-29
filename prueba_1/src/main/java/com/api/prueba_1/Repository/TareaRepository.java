package com.api.prueba_1.Repository;


import com.api.prueba_1.Model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TareaRepository {

    private Map<Long, Tarea> datos = new HashMap<>();

    public List<Tarea>findAll(){   //Este método es el equivalente a hacer un SELECT *FROM  Tareas en una base de datos SQL Su objetivo es devolverte todas las tareas que existan guardadas//
        return new ArrayList<>(datos.values());
    }

    public Optional<Tarea> findById(Long id){
        return Optional.ofNullable(datos.get(id));

    }

    public Tarea guardar(Tarea tarea){ //Guarda la nueva tarea ingresada
        datos.put(tarea.getId(),tarea);
        return tarea;
    }

    public void eliminar (long id){ //elimina la tarea en base al id
        datos.remove(id);
    }

}
