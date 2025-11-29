package com.example.demo.repository;

import com.example.demo.entity.CursoEntity;
import com.example.demo.entity.EstudianteEntity;
import com.example.demo.entity.MatriculaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository extends JpaRepository<MatriculaEntity, Long> {
    List<MatriculaEntity> findByEstudiante(EstudianteEntity estudiante);
    List<MatriculaEntity> findByCurso(CursoEntity curso);
    Optional<MatriculaEntity> findByEstudianteAndCurso(EstudianteEntity estudiante, CursoEntity curso);
}
