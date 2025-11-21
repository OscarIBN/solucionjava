package com.miniblog.service;

import com.miniblog.dto.UsuarioDTO;
import com.miniblog.entity.Usuario;
import com.miniblog.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    public List<UsuarioDTO> findAll() {
        return usuarioRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public UsuarioDTO findById(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        return convertToDTO(usuario);
    }
    
    public UsuarioDTO create(UsuarioDTO usuarioDTO) {
        if (usuarioRepository.findByUsuario(usuarioDTO.getUsuario()).isPresent()) {
            throw new RuntimeException("El usuario ya existe: " + usuarioDTO.getUsuario());
        }
        Usuario usuario = new Usuario();
        usuario.setUsuario(usuarioDTO.getUsuario());
        usuario.setContraseña(usuarioDTO.getContraseña());
        usuario.setEstado(usuarioDTO.getEstado());
        Usuario saved = usuarioRepository.save(usuario);
        return convertToDTO(saved);
    }
    
    public UsuarioDTO update(Long id, UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        
        if (!usuario.getUsuario().equals(usuarioDTO.getUsuario())) {
            if (usuarioRepository.findByUsuario(usuarioDTO.getUsuario()).isPresent()) {
                throw new RuntimeException("El usuario ya existe: " + usuarioDTO.getUsuario());
            }
        }
        
        usuario.setUsuario(usuarioDTO.getUsuario());
        usuario.setContraseña(usuarioDTO.getContraseña());
        usuario.setEstado(usuarioDTO.getEstado());
        Usuario updated = usuarioRepository.save(usuario);
        return convertToDTO(updated);
    }
    
    public void delete(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con id: " + id);
        }
        usuarioRepository.deleteById(id);
    }
    
    private UsuarioDTO convertToDTO(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getId(),
                usuario.getUsuario(),
                usuario.getContraseña(),
                usuario.getEstado()
        );
    }
}

