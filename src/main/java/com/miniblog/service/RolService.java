package com.miniblog.service;

import com.miniblog.dto.RolDTO;
import com.miniblog.entity.Rol;
import com.miniblog.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RolService {
    
    @Autowired
    private RolRepository rolRepository;
    
    public List<RolDTO> findAll() {
        return rolRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public RolDTO findById(Long id) {
        Rol rol = rolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con id: " + id));
        return convertToDTO(rol);
    }
    
    public RolDTO create(RolDTO rolDTO) {
        Rol rol = new Rol();
        rol.setTipo(rolDTO.getTipo());
        Rol saved = rolRepository.save(rol);
        return convertToDTO(saved);
    }
    
    public RolDTO update(Long id, RolDTO rolDTO) {
        Rol rol = rolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con id: " + id));
        rol.setTipo(rolDTO.getTipo());
        Rol updated = rolRepository.save(rol);
        return convertToDTO(updated);
    }
    
    public void delete(Long id) {
        if (!rolRepository.existsById(id)) {
            throw new RuntimeException("Rol no encontrado con id: " + id);
        }
        rolRepository.deleteById(id);
    }
    
    private RolDTO convertToDTO(Rol rol) {
        return new RolDTO(rol.getId(), rol.getTipo());
    }
}

