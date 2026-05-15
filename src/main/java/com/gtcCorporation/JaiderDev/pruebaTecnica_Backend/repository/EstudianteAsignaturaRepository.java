package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.repository;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.EstudianteAsignatura;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.EstudianteAsignaturaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteAsignaturaRepository extends JpaRepository<EstudianteAsignatura, EstudianteAsignaturaId> {
}
