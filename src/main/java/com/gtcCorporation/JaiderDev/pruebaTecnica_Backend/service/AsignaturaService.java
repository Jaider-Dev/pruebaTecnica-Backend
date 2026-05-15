package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.service;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.exception.ResourceNotFoundException;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper.AsignaturaMapper;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Asignatura;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.AsignaturaDTO;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.repository.AsignaturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsignaturaService {
    @Autowired private AsignaturaRepository repository;
    @Autowired private AsignaturaMapper mapper;

    public List<AsignaturaDTO> listarTodos() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    public AsignaturaDTO guardar(AsignaturaDTO dto) {
        Asignatura entidad = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entidad));
    }

    public AsignaturaDTO obtenerPorId(Integer id) {
        Asignatura e = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asignatura con ID " + id + " no encontrado"));
        return mapper.toDto(e);
    }

    public void eliminar(Integer id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("No se puede eliminar: ID no encontrado");
        repository.deleteById(id);
    }
}
