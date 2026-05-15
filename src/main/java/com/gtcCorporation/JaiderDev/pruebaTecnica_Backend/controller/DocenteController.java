package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.controller;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.ApiResponse;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.DocenteDTO;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.service.DocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/docentes")
public class DocenteController {
    @Autowired
    private DocenteService service;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DocenteDTO>>> listar() {
        var data = service.listarTodos();
        return ResponseEntity.ok(new ApiResponse<>(data, "Lista de docentes obtenida", 200));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DocenteDTO>> crear(@RequestBody DocenteDTO dto) {
        var data = service.guardar(dto);
        return new ResponseEntity<>(new ApiResponse<>(data, "Docente creado", 201), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DocenteDTO>> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(new ApiResponse<>(service.obtenerPorId(id), "Encontrado", 200));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.ok(new ApiResponse<>(null, "Docente eliminado con éxito", 200));
    }
}
