package com.miniblog.service;

import com.miniblog.dto.PersonaDTO;
import com.miniblog.entity.Persona;
import com.miniblog.entity.Usuario;
import com.miniblog.repository.PersonaRepository;
import com.miniblog.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PersonaService {
    
    @Autowired
    private PersonaRepository personaRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    public List<PersonaDTO> findAll() {
        return personaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public PersonaDTO findById(Long id) {
        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + id));
        return convertToDTO(persona);
    }
    
    public PersonaDTO create(PersonaDTO personaDTO) {
        Usuario usuario = usuarioRepository.findById(personaDTO.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + personaDTO.getIdUsuario()));
        
        if (personaRepository.findByUsuarioId(personaDTO.getIdUsuario()).isPresent()) {
            throw new RuntimeException("El usuario ya tiene una persona asociada");
        }
        
        Persona persona = new Persona();
        persona.setNombres(personaDTO.getNombres());
        persona.setApellidos(personaDTO.getApellidos());
        persona.setSexo(personaDTO.getSexo());
        persona.setPais(personaDTO.getPais());
        persona.setDireccion(personaDTO.getDireccion());
        persona.setUsuario(usuario);
        
        Persona saved = personaRepository.save(persona);
        return convertToDTO(saved);
    }
    
    public PersonaDTO update(Long id, PersonaDTO personaDTO) {
        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + id));
        
        persona.setNombres(personaDTO.getNombres());
        persona.setApellidos(personaDTO.getApellidos());
        persona.setSexo(personaDTO.getSexo());
        persona.setPais(personaDTO.getPais());
        persona.setDireccion(personaDTO.getDireccion());
        
        Persona updated = personaRepository.save(persona);
        return convertToDTO(updated);
    }
    
    public void delete(Long id) {
        if (!personaRepository.existsById(id)) {
            throw new RuntimeException("Persona no encontrada con id: " + id);
        }
        personaRepository.deleteById(id);
    }
    
    private PersonaDTO convertToDTO(Persona persona) {
        return new PersonaDTO(
                persona.getId(),
                persona.getNombres(),
                persona.getApellidos(),
                persona.getSexo(),
                persona.getPais(),
                persona.getDireccion(),
                persona.getUsuario().getId()
        );
    }
}

