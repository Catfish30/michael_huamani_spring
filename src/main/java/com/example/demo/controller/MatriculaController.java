package com.example.demo.controller;

import com.example.demo.dto.request.CreateMatriculaRequest;
import com.example.demo.dto.request.UpdateNotaRequest;
import com.example.demo.dto.response.MatriculaDto;
import com.example.demo.service.MatriculaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/matricula")
public class MatriculaController {
    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @PostMapping("/save")
    public ResponseEntity<MatriculaDto> save(@RequestBody CreateMatriculaRequest request) {
        MatriculaDto dto = matriculaService.createMatricula(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/estudiante/{dni}")
    public List<MatriculaDto> listByEstudiante(@PathVariable String dni) {
        return matriculaService.getMatriculasByEstudiante(dni);
    }

    @PutMapping("/nota/{id}")
    public MatriculaDto updateNota(@PathVariable Long id, @RequestBody UpdateNotaRequest request) {
        return matriculaService.updateNota(id, request);
    }

    @GetMapping("/promedio/{dni}")
    public ResponseEntity<Double> promedio(@PathVariable String dni) {
        Double promedio = matriculaService.getPromedioNotasEstudiante(dni);
        if (promedio == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(promedio);
    }
}
