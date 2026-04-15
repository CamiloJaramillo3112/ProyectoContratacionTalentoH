package com.integrador.contratacion.infrastructure.in.controllers;

import com.integrador.contratacion.application.inputport.PostulacionUseCase;
import com.integrador.contratacion.domain.Postulacion;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/postulaciones")
public class PostulacionController {

    private final PostulacionUseCase postulacionUseCase;

    public PostulacionController(PostulacionUseCase postulacionUseCase) {
        this.postulacionUseCase = postulacionUseCase;
    }

    @PostMapping
    public ResponseEntity<Postulacion> crear(@RequestBody Postulacion postulacion) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(postulacionUseCase.crearPostulacion(postulacion));
    }

    @GetMapping
    public ResponseEntity<List<Postulacion>> obtenerTodas() {
        return ResponseEntity.ok(postulacionUseCase.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Postulacion> obtenerPorId(@PathVariable Long id) {
        return postulacionUseCase.obtenerPostulacionPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Postulacion> actualizar(@PathVariable Long id, @RequestBody Postulacion postulacion) {
        Postulacion actualizada = postulacionUseCase.actualizarPostulacion(id, postulacion);
        if (actualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        postulacionUseCase.eliminarPostulacion(id);
        return ResponseEntity.noContent().build();
    }
}
