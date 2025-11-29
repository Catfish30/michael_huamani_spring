package com.example.demo.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class EstudianteMatriculadoDto {
    private String dni;
    private String nombreCompleto;
    private BigDecimal nota;
}
