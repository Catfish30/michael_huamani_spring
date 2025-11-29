package com.example.demo.service;

import com.example.demo.dto.request.CreateEstudianteRequest;
import com.example.demo.dto.request.UpdateEstudianteRequest;
import com.example.demo.dto.response.EstudianteDto;

public interface EstudianteService {
    EstudianteDto createEstudiante(CreateEstudianteRequest request);
    EstudianteDto getEstudianteByDni(String dni);
    EstudianteDto updateEstudiante(String dni, UpdateEstudianteRequest request);
}
