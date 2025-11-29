package com.example.demo.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCursoRequest {
    private String codigo;
    private String nombre;
    private String profesor;
    private Integer creditos;
}
