package com.example.demo.service.impl;

import com.example.demo.dto.request.CreateMatriculaRequest;
import com.example.demo.dto.request.UpdateNotaRequest;
import com.example.demo.dto.response.MatriculaDto;
import com.example.demo.entity.CursoEntity;
import com.example.demo.entity.EstudianteEntity;
import com.example.demo.entity.MatriculaEntity;
import com.example.demo.repository.CursoRepository;
import com.example.demo.repository.EstudianteRepository;
import com.example.demo.repository.MatriculaRepository;
import com.example.demo.service.MatriculaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class MatriculaServiceImpl implements MatriculaService {
    private final MatriculaRepository matriculaRepository;
    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;

    public MatriculaServiceImpl(MatriculaRepository matriculaRepository, EstudianteRepository estudianteRepository, CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.estudianteRepository = estudianteRepository;
        this.cursoRepository = cursoRepository;
    }

    @Override
    public MatriculaDto createMatricula(CreateMatriculaRequest request) {
        EstudianteEntity estudiante = estudianteRepository.findById(request.getEstudianteDni()).orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        CursoEntity curso = cursoRepository.findById(request.getCursoId()).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        matriculaRepository.findByEstudianteAndCurso(estudiante, curso).ifPresent(m -> {
            throw new RuntimeException("El estudiante ya esta matriculado en este curso");
        });
        MatriculaEntity entity = new MatriculaEntity();
        entity.setEstudiante(estudiante);
        entity.setCurso(curso);
        MatriculaEntity saved = matriculaRepository.save(entity);
        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatriculaDto> getMatriculasByEstudiante(String dni) {
        EstudianteEntity estudiante = estudianteRepository.findById(dni).orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        List<MatriculaEntity> matriculas = matriculaRepository.findByEstudiante(estudiante);
        List<MatriculaDto> result = new ArrayList<>();
        for (MatriculaEntity m : matriculas) {
            result.add(toDto(m));
        }
        return result;
    }

    @Override
    public MatriculaDto updateNota(Long matriculaId, UpdateNotaRequest request) {
        MatriculaEntity entity = matriculaRepository.findById(matriculaId).orElseThrow(() -> new RuntimeException("Matricula no encontrada"));
        entity.setNota(request.getNota());
        MatriculaEntity updated = matriculaRepository.save(entity);
        return toDto(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public Double getPromedioNotasEstudiante(String dni) {
        EstudianteEntity estudiante = estudianteRepository.findById(dni).orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        List<MatriculaEntity> matriculas = matriculaRepository.findByEstudiante(estudiante);
        double sum = 0.0;
        int count = 0;
        for (MatriculaEntity m : matriculas) {
            if (m.getNota() != null) {
                sum = sum + m.getNota().doubleValue();
                count = count + 1;
            }
        }
        if (count == 0) {
            return null;
        }
        return sum / count;
    }

    private MatriculaDto toDto(MatriculaEntity entity) {
        MatriculaDto dto = new MatriculaDto();
        dto.setId(entity.getId());
        String nombreEstudiante = entity.getEstudiante().getNombre() + " " + entity.getEstudiante().getApellido();
        dto.setEstudiante(nombreEstudiante);
        dto.setCurso(entity.getCurso().getNombre());
        dto.setFechaInscripcion(entity.getFechaInscripcion());
        dto.setNota(entity.getNota());
        return dto;
    }
}
