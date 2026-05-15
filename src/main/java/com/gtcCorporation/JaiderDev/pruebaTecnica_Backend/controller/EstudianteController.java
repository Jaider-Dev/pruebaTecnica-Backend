package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.controller;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.ApiResponse;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.EstudianteDTO;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {
    @Autowired
    private EstudianteService service;

    @GetMapping
    public ResponseEntity<ApiResponse<List<EstudianteDTO>>> listar() {
        var data = service.listarTodos();
        return ResponseEntity.ok(new ApiResponse<>(data, "Lista obtenida", 200));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EstudianteDTO>> crear(@RequestBody EstudianteDTO dto) {
        var data = service.guardar(dto);
        return new ResponseEntity<>(new ApiResponse<>(data, "Estudiante creado", 201), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EstudianteDTO>> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(new ApiResponse<>(service.obtenerPorId(id), "Encontrado", 200));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.ok(new ApiResponse<>(null, "Eliminado con éxito", 200));
    }
}