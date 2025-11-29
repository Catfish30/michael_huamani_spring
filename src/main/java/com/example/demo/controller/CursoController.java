package com.example.demo.controller;

import com.example.demo.dto.request.CreateCursoRequest;
import com.example.demo.dto.request.UpdateCursoRequest;
import com.example.demo.dto.response.CursoDto;
import com.example.demo.dto.response.EstudianteMatriculadoDto;
import com.example.demo.service.CursoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/curso")
public class CursoController {
    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping("/save")
    public ResponseEntity<CursoDto> save(@RequestBody CreateCursoRequest request) {
        CursoDto dto = cursoService.createCurso(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/get/{id}")
    public CursoDto findById(@PathVariable Long id) {
        return cursoService.getCursoById(id);
    }

    @GetMapping("/list")
    public List<CursoDto> list() {
        return cursoService.listCursos();
    }

    @PutMapping("/update/{id}")
    public CursoDto update(@PathVariable Long id, @RequestBody UpdateCursoRequest request) {
        return cursoService.updateCurso(id, request);
    }

    @GetMapping("/{id}/estudiantes")
    public List<EstudianteMatriculadoDto> listEstudiantes(@PathVariable Long id) {
        return cursoService.listEstudiantesByCurso(id);
    }
}
