package com.example.demo.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateMatriculaRequest {
    private String estudianteDni;
    private Long cursoId;
}
