package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.service;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.exception.ResourceNotFoundException;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper.DocenteMapper;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Docente;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.DocenteDTO;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.repository.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocenteService {
    @Autowired private DocenteRepository repository;
    @Autowired private DocenteMapper mapper;

    public List<DocenteDTO> listarTodos() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    public DocenteDTO guardar(DocenteDTO dto) {
        Docente entidad = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entidad));
    }

    public DocenteDTO obtenerPorId(Integer id) {
        Docente e = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Docente con ID " + id + " no encontrado"));
        return mapper.toDto(e);
    }

    public void eliminar(Integer id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("No se puede eliminar: ID no encontrado");
        repository.deleteById(id);
    }
}
