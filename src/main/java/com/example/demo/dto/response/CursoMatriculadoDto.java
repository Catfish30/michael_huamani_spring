package com.example.demo.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CursoMatriculadoDto {
    private String codigo;
    private String nombre;
    private BigDecimal nota;
}
