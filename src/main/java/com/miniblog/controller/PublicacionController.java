package com.miniblog.controller;

import com.miniblog.dto.PublicacionDTO;
import com.miniblog.service.PublicacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publicaciones")
public class PublicacionController {
    
    @Autowired
    private PublicacionService publicacionService;
    
    @GetMapping
    public ResponseEntity<List<PublicacionDTO>> getAllPublicaciones() {
        return ResponseEntity.ok(publicacionService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PublicacionDTO> getPublicacionById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(publicacionService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/persona/{personaId}")
    public ResponseEntity<List<PublicacionDTO>> getPublicacionesByPersona(@PathVariable Long personaId) {
        return ResponseEntity.ok(publicacionService.findByPersonaId(personaId));
    }
    
    @PostMapping
    public ResponseEntity<PublicacionDTO> createPublicacion(@RequestBody PublicacionDTO publicacionDTO) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(publicacionService.create(publicacionDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}

