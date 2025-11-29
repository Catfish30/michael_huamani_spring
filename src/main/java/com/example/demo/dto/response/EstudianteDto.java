package com.example.demo.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class EstudianteDto {
    private String dni;
    private String nombre;
    private String apellido;
    private String email;
    private LocalDate fechaNacimiento;
    private List<CursoMatriculadoDto> cursosMatriculados;
}
