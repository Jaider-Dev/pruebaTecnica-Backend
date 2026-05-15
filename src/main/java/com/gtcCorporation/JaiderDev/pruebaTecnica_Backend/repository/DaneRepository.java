package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.repository;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Dane;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DaneRepository extends JpaRepository<Dane, Integer> {
}
