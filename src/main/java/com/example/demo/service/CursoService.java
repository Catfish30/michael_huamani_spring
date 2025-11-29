package com.example.demo.service;

import com.example.demo.dto.request.CreateCursoRequest;
import com.example.demo.dto.request.UpdateCursoRequest;
import com.example.demo.dto.response.CursoDto;
import com.example.demo.dto.response.EstudianteMatriculadoDto;

import java.util.List;

public interface CursoService {
    CursoDto createCurso(CreateCursoRequest request);
    CursoDto getCursoById(Long id);
    List<CursoDto> listCursos();
    CursoDto updateCurso(Long id, UpdateCursoRequest request);
    List<EstudianteMatriculadoDto> listEstudiantesByCurso(Long id);
}
