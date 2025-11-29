package com.example.demo.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class MatriculaDto {
    private Long id;
    private String estudiante;
    private String curso;
    private LocalDate fechaInscripcion;
    private BigDecimal nota;
}
