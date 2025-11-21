package com.miniblog.service;

import com.miniblog.dto.PublicacionDTO;
import com.miniblog.entity.Persona;
import com.miniblog.entity.Publicacion;
import com.miniblog.repository.PersonaRepository;
import com.miniblog.repository.PublicacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PublicacionService {
    
    @Autowired
    private PublicacionRepository publicacionRepository;
    
    @Autowired
    private PersonaRepository personaRepository;
    
    public List<PublicacionDTO> findAll() {
        return publicacionRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PublicacionDTO findById(Long id) {
        Publicacion publicacion = publicacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Publicación no encontrada con id: " + id));
        return convertToDTO(publicacion);
    }
    
    public List<PublicacionDTO> findByPersonaId(Long personaId) {
        return publicacionRepository.findByPersonaId(personaId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PublicacionDTO create(PublicacionDTO publicacionDTO) {
        Persona persona = personaRepository.findById(publicacionDTO.getIdPersona())
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + publicacionDTO.getIdPersona()));
        
        Publicacion publicacion = new Publicacion();
        publicacion.setCuerpo(publicacionDTO.getCuerpo());
        publicacion.setPersona(persona);
        
        Publicacion saved = publicacionRepository.save(publicacion);
        return convertToDTO(saved);
    }
    
    private PublicacionDTO convertToDTO(Publicacion publicacion) {
        return new PublicacionDTO(
                publicacion.getId(),
                publicacion.getCuerpo(),
                publicacion.getPersona().getId()
        );
    }
}

