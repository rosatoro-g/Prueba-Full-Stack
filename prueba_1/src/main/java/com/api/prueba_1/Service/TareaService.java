package com.api.prueba_1.Service;

import com.api.prueba_1.Model.Tarea;
import com.api.prueba_1.Repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {
    @Autowired
    TareaRepository TareaRepository;

    public List<Tarea>lista(){
        return TareaRepository.findAll();
    }

    public Tarea crear(Tarea tarea){
        return TareaRepository.guardar(tarea);
    }
    public Tarea llamar(long id){
        return TareaRepository.findById(id).orElseThrow(()-> new RuntimeException("Tarea No Encontrada por ID"));
    }

    public Tarea actualizar(long id, Tarea tarea){
        Tarea existe = llamar(id);
        existe.setDescripcion(tarea.getDescripcion());
        existe.setEstado(tarea.getEstado());
        existe.setPrioridad(tarea.getPrioridad());
        existe.setResponsable(tarea.getResponsable());
        existe.setFecha(tarea.getFecha());
        return TareaRepository.guardar(existe);
    }

    public void eliminar(long id){
        llamar(id);
        TareaRepository.eliminar(id);
    }

    public List<Tarea>BuscarPorResponsable(String Responsable){
        return TareaRepository.findAll().stream().filter(tarea -> tarea.getResponsable().equalsIgnoreCase(Responsable)).toList();

    }

}
