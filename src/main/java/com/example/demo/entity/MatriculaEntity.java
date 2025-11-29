package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
        name = "matricula",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"estudiante_dni", "curso_id"})
        }
)
@Getter
@Setter
public class MatriculaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "estudiante_dni", referencedColumnName = "dni")
    private EstudianteEntity estudiante;
    @ManyToOne(optional = false)
    @JoinColumn(name = "curso_id", referencedColumnName = "id")
    private CursoEntity curso;
    @Column(name = "fechaInscripcion")
    private LocalDate fechaInscripcion = LocalDate.now();
    @Column(precision = 3, scale = 1)
    private BigDecimal nota;
}
