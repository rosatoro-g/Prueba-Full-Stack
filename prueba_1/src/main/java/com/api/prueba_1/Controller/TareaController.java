package com.api.prueba_1.Controller;

import com.api.prueba_1.Model.Tarea;
import com.api.prueba_1.Service.TareaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Tareas")


public class TareaController {
    @Autowired
    TareaService TareaService;
    @GetMapping
    public ResponseEntity<List<Tarea>>lista(){
        return ResponseEntity.ok(TareaService.lista());

    }

    @PostMapping
    public ResponseEntity<Tarea>crear(@Valid @RequestBody Tarea tarea){
        return ResponseEntity.ok(TareaService.crear(tarea));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea>llamar(@PathVariable long id){
        return ResponseEntity.ok(TareaService.llamar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizar (@PathVariable long id, @Valid @RequestBody Tarea tarea){
        return ResponseEntity.ok(TareaService.actualizar(id, tarea));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar (@PathVariable long id){
        TareaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/Responsables/{Responsable}")
    public ResponseEntity<List<Tarea>>BuscarPorResponsable(@PathVariable String Responsable){
        return ResponseEntity.ok(TareaService.BuscarPorResponsable(Responsable));
    }
}
