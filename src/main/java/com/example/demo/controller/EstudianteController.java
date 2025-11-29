package com.example.demo.controller;

import com.example.demo.dto.request.CreateEstudianteRequest;
import com.example.demo.dto.request.UpdateEstudianteRequest;
import com.example.demo.dto.response.EstudianteDto;
import com.example.demo.service.EstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/estudiante")
public class EstudianteController {
    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping("/save")
    public ResponseEntity<EstudianteDto> save(@RequestBody CreateEstudianteRequest request) {
        EstudianteDto dto = estudianteService.createEstudiante(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/get/{dni}")
    public EstudianteDto findByDni(@PathVariable String dni) {
        return estudianteService.getEstudianteByDni(dni);
    }

    @PutMapping("/update/{dni}")
    public EstudianteDto update(@PathVariable String dni, @RequestBody UpdateEstudianteRequest request) {
        return estudianteService.updateEstudiante(dni, request);
    }
}
