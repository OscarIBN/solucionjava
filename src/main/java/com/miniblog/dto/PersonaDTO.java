package com.miniblog.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonaDTO {
    private Long id;
    private String nombres;
    private String apellidos;
    private String sexo;
    private String pais;
    private String direccion;
    private Long idUsuario;
}

