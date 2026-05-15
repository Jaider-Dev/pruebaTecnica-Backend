package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.service;


import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.exception.ResourceNotFoundException;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper.EstudianteMapper;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Estudiante;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.EstudianteDTO;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {
    @Autowired private EstudianteRepository repository;
    @Autowired private EstudianteMapper mapper;

    public List<EstudianteDTO> listarTodos() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    public EstudianteDTO guardar(EstudianteDTO dto) {
        Estudiante entidad = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entidad));
    }

    public EstudianteDTO obtenerPorId(Integer id) {
        Estudiante e = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante con ID " + id + " no encontrado"));
        return mapper.toDto(e);
    }

    public void eliminar(Integer id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("No se puede eliminar: ID no encontrado");
        repository.deleteById(id);
    }
}