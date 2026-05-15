package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "estudiante")
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipodocumento", nullable = false)
    private TipoDocumento tipoDocumento;

    @Column(name = "numerodocumento", length = 45)
    private String numeroDocumento;

    @Column(length = 45)
    private String nombre;

    @Column(length = 45)
    private String apellidos;

    @Column(name = "fecha_nacimiento", length = 45)
    private String fechaNacimiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_grado", nullable = false)
    private Grado grado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_dane", nullable = false)
    private Dane dane;

    @Column(length = 45)
    private String direccion;

    @Column(length = 45)
    private String email;

    @Column(length = 45)
    private String fijo;

    @Column(length = 45)
    private String celular;
}