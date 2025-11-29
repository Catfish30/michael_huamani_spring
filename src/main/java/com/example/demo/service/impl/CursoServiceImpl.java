package com.example.demo.service.impl;

import com.example.demo.dto.request.CreateCursoRequest;
import com.example.demo.dto.request.UpdateCursoRequest;
import com.example.demo.dto.response.CursoDto;
import com.example.demo.dto.response.EstudianteMatriculadoDto;
import com.example.demo.entity.CursoEntity;
import com.example.demo.entity.MatriculaEntity;
import com.example.demo.repository.CursoRepository;
import com.example.demo.repository.MatriculaRepository;
import com.example.demo.service.CursoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CursoServiceImpl implements CursoService {
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;

    public CursoServiceImpl(CursoRepository cursoRepository, MatriculaRepository matriculaRepository) {
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
    }

    @Override
    public CursoDto createCurso(CreateCursoRequest request) {
        CursoEntity entity = new CursoEntity();
        entity.setCodigo(request.getCodigo());
        entity.setNombre(request.getNombre());
        entity.setProfesor(request.getProfesor());
        entity.setCreditos(request.getCreditos());
        CursoEntity saved = cursoRepository.save(entity);
        CursoDto dto = toDto(saved);
        dto.setEstudiantesMatriculados(new ArrayList<>());
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public CursoDto getCursoById(Long id) {
        CursoEntity entity = cursoRepository.findById(id).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        return buildCursoDtoWithEstudiantes(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CursoDto> listCursos() {
        List<CursoDto> result = new ArrayList<>();
        for (CursoEntity entity : cursoRepository.findAll()) {
            result.add(buildCursoDtoWithEstudiantes(entity));
        }
        return result;
    }

    @Override
    public CursoDto updateCurso(Long id, UpdateCursoRequest request) {
        CursoEntity entity = cursoRepository.findById(id).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        entity.setNombre(request.getNombre());
        entity.setProfesor(request.getProfesor());
        entity.setCreditos(request.getCreditos());
        CursoEntity updated = cursoRepository.save(entity);
        return buildCursoDtoWithEstudiantes(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstudianteMatriculadoDto> listEstudiantesByCurso(Long id) {
        CursoEntity entity = cursoRepository.findById(id).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        List<MatriculaEntity> matriculas = matriculaRepository.findByCurso(entity);
        List<EstudianteMatriculadoDto> estudiantes = new ArrayList<>();
        for (MatriculaEntity m : matriculas) {
            EstudianteMatriculadoDto e = new EstudianteMatriculadoDto();
            e.setDni(m.getEstudiante().getDni());
            String nombreCompleto = m.getEstudiante().getNombre() + " " + m.getEstudiante().getApellido();
            e.setNombreCompleto(nombreCompleto);
            e.setNota(m.getNota());
            estudiantes.add(e);
        }
        return estudiantes;
    }

    private CursoDto toDto(CursoEntity entity) {
        CursoDto dto = new CursoDto();
        dto.setId(entity.getId());
        dto.setCodigo(entity.getCodigo());
        dto.setNombre(entity.getNombre());
        dto.setProfesor(entity.getProfesor());
        dto.setCreditos(entity.getCreditos());
        return dto;
    }

    private CursoDto buildCursoDtoWithEstudiantes(CursoEntity entity) {
        CursoDto dto = toDto(entity);
        List<MatriculaEntity> matriculas = matriculaRepository.findByCurso(entity);
        List<EstudianteMatriculadoDto> estudiantes = new ArrayList<>();
        for (MatriculaEntity m : matriculas) {
            EstudianteMatriculadoDto e = new EstudianteMatriculadoDto();
            e.setDni(m.getEstudiante().getDni());
            String nombreCompleto = m.getEstudiante().getNombre() + " " + m.getEstudiante().getApellido();
            e.setNombreCompleto(nombreCompleto);
            e.setNota(m.getNota());
            estudiantes.add(e);
        }
        dto.setEstudiantesMatriculados(estudiantes);
        return dto;
    }
}
