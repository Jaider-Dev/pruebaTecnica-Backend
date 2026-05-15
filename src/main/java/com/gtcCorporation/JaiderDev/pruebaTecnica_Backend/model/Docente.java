package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "docente")
@NoArgsConstructor
@AllArgsConstructor
public class Docente {
    @Id
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipodocumento", nullable = false)
    private TipoDocumento tipoDocumento;

    @Column(name = "numerodocumento", length = 45)
    private String numeroDocumento;

    @Column(length = 45)
    private String nombres;

    @Column(length = 45)
    private String apellidos;

    @Column(name = "fecha_nacimiento", length = 45)
    private String fechaNacimiento;

    @Column(name = "asig_dictadas")
    private Integer asigDictadas;

    @Column(name = "grado_escolaridad", length = 45)
    private String gradoEscolaridad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_gradoresponsable", nullable = false)
    private Grado gradoResponsable;

    @Column(length = 45)
    private String email;

    @Column(length = 45)
    private String fijo;

    @Column(length = 45)
    private String celular;
}
