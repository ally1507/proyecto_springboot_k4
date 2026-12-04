package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.service.DetalleVentaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalleventa")
@RequiredArgsConstructor
public class DetalleVentaController {

    private final DetalleVentaService detalleVentaService;

    @PostMapping
    public ResponseEntity<DetalleVentaResponseDto> crear(
            @Valid @RequestBody DetalleVentaRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(detalleVentaService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> update(
            @Valid @RequestBody DetalleVentaRequestDto dto,
            @PathVariable Long id) {

        return ResponseEntity.ok(detalleVentaService.actualizar(dto, id));
    }

    @GetMapping
    public ResponseEntity<List<DetalleVentaResponseDto>> listar() {

        return ResponseEntity.ok(detalleVentaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> buscarId(
            @PathVariable Long id) {

        return ResponseEntity.ok(detalleVentaService.buscarId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        detalleVentaService.eliminar(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}