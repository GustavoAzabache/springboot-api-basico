package com.me.test_springboot.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.me.test_springboot.entity.TareaEntity;
import com.me.test_springboot.entity.enums.EstadoEnum;
import com.me.test_springboot.service.interfaces.TareaService;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    /*
     * VERBOS HTTP
     * 
     * GET - PEDIR recursos al servidor
     * POST - CREAR recursos en el servidor
     * PUT - ACTUALIZAR recursos en el servidor
     * DELETE - ELIMINAR recursos en el servidor
     * 
     * RESPUESTAS HTTP
     * 
     * 200: OK
     * 201: CREATE
     * 204: NO CONTENT
     * 404: NOT FOUND
     * 500: INTERNAL SERVER ERROR
     * 
     * ResponseEntity -> Entidad de Respuesta
     * 
     */

    @Autowired
    private TareaService tareaService;

    @GetMapping("/findAll")
    public ResponseEntity<List<TareaEntity>> findAll() {
        return ResponseEntity.ok(tareaService.findAll());
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<TareaEntity> findById(@PathVariable Long id) {
        return ResponseEntity.ok(tareaService.findById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<TareaEntity> create(@RequestBody TareaEntity tareaEntity) {
        return ResponseEntity.created(URI.create("/api/tareas")).body(tareaService.create(tareaEntity));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<TareaEntity> update(@PathVariable Long id, @RequestBody TareaEntity tareaEntity) {
        return ResponseEntity.created(URI.create("/api/tareas")).body(tareaService.update(id, tareaEntity));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tareaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filtrar/{estado}")
    public ResponseEntity<List<TareaEntity>> filtrarTareas(@PathVariable EstadoEnum estado) {
        return ResponseEntity.ok(tareaService.filtrarTareas(estado));
    }

}
