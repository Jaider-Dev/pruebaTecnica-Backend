package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "dane")
@NoArgsConstructor
@AllArgsConstructor
public class Dane {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 45)
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipodane", nullable = false)
    private TipoDane tipoDane;
}
