package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "estudiante_asignatura")
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteAsignatura {

    @EmbeddedId
    private EstudianteAsignaturaId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idEstudiante")
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idAsignatura")
    @JoinColumn(name = "id_asignatura")
    private Asignatura asignatura;

    @Column
    private Double nota;

    @Column
    private Integer periodo;
}
