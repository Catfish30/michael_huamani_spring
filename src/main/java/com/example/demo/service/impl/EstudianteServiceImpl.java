package com.example.demo.service.impl;

import com.example.demo.dto.request.CreateEstudianteRequest;
import com.example.demo.dto.request.UpdateEstudianteRequest;
import com.example.demo.dto.response.CursoMatriculadoDto;
import com.example.demo.dto.response.EstudianteDto;
import com.example.demo.entity.EstudianteEntity;
import com.example.demo.entity.MatriculaEntity;
import com.example.demo.repository.EstudianteRepository;
import com.example.demo.repository.MatriculaRepository;
import com.example.demo.service.EstudianteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class EstudianteServiceImpl implements EstudianteService {
    private final EstudianteRepository estudianteRepository;
    private final MatriculaRepository matriculaRepository;

    public EstudianteServiceImpl(EstudianteRepository estudianteRepository, MatriculaRepository matriculaRepository) {
        this.estudianteRepository = estudianteRepository;
        this.matriculaRepository = matriculaRepository;
    }

    @Override
    public EstudianteDto createEstudiante(CreateEstudianteRequest request) {
        EstudianteEntity entity = new EstudianteEntity();
        entity.setDni(request.getDni());
        entity.setNombre(request.getNombre());
        entity.setApellido(request.getApellido());
        entity.setEmail(request.getEmail());
        entity.setFechaNacimiento(request.getFechaNacimiento());
        EstudianteEntity saved = estudianteRepository.save(entity);
        EstudianteDto dto = toDto(saved);
        dto.setCursosMatriculados(new ArrayList<>());
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public EstudianteDto getEstudianteByDni(String dni) {
        EstudianteEntity entity = estudianteRepository.findById(dni).orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        EstudianteDto dto = toDto(entity);
        List<MatriculaEntity> matriculas = matriculaRepository.findByEstudiante(entity);
        List<CursoMatriculadoDto> cursos = new ArrayList<>();
        for (MatriculaEntity m : matriculas) {
            CursoMatriculadoDto c = new CursoMatriculadoDto();
            c.setCodigo(m.getCurso().getCodigo());
            c.setNombre(m.getCurso().getNombre());
            c.setNota(m.getNota());
            cursos.add(c);
        }
        dto.setCursosMatriculados(cursos);
        return dto;
    }

    @Override
    public EstudianteDto updateEstudiante(String dni, UpdateEstudianteRequest request) {
        EstudianteEntity entity = estudianteRepository.findById(dni).orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        entity.setNombre(request.getNombre());
        entity.setApellido(request.getApellido());
        entity.setEmail(request.getEmail());
        entity.setFechaNacimiento(request.getFechaNacimiento());
        EstudianteEntity updated = estudianteRepository.save(entity);
        EstudianteDto dto = toDto(updated);
        List<MatriculaEntity> matriculas = matriculaRepository.findByEstudiante(updated);
        List<CursoMatriculadoDto> cursos = new ArrayList<>();
        for (MatriculaEntity m : matriculas) {
            CursoMatriculadoDto c = new CursoMatriculadoDto();
            c.setCodigo(m.getCurso().getCodigo());
            c.setNombre(m.getCurso().getNombre());
            c.setNota(m.getNota());
            cursos.add(c);
        }
        dto.setCursosMatriculados(cursos);
        return dto;
    }

    private EstudianteDto toDto(EstudianteEntity entity) {
        EstudianteDto dto = new EstudianteDto();
        dto.setDni(entity.getDni());
        dto.setNombre(entity.getNombre());
        dto.setApellido(entity.getApellido());
        dto.setEmail(entity.getEmail());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        return dto;
    }
}
