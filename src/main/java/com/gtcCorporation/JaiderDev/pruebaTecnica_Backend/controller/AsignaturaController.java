package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.controller;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.ApiResponse;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.AsignaturaDTO;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.service.AsignaturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asignaturas")
public class AsignaturaController {
    @Autowired
    private AsignaturaService service;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AsignaturaDTO>>> listar() {
        var data = service.listarTodos();
        return ResponseEntity.ok(new ApiResponse<>(data, "Lista de asignaturas obtenida", 200));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AsignaturaDTO>> crear(@RequestBody AsignaturaDTO dto) {
        var data = service.guardar(dto);
        return new ResponseEntity<>(new ApiResponse<>(data, "Asignatura creada", 201), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AsignaturaDTO>> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(new ApiResponse<>(service.obtenerPorId(id), "Encontrada", 200));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.ok(new ApiResponse<>(null, "Asignatura eliminada con éxito", 200));
    }
}
