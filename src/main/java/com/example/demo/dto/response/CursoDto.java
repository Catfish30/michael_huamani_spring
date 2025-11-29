package com.example.demo.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CursoDto {
    private Long id;
    private String codigo;
    private String nombre;
    private String profesor;
    private Integer creditos;
    private List<EstudianteMatriculadoDto> estudiantesMatriculados;
}
