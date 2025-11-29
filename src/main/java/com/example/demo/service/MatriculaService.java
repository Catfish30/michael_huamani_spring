package com.example.demo.service;

import com.example.demo.dto.request.CreateMatriculaRequest;
import com.example.demo.dto.request.UpdateNotaRequest;
import com.example.demo.dto.response.MatriculaDto;

import java.util.List;

public interface MatriculaService {
    MatriculaDto createMatricula(CreateMatriculaRequest request);
    List<MatriculaDto> getMatriculasByEstudiante(String dni);
    MatriculaDto updateNota(Long matriculaId, UpdateNotaRequest request);
    Double getPromedioNotasEstudiante(String dni);
}
