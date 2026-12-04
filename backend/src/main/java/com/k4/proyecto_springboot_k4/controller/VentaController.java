package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_springboot_k4.service.VentaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/venta")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;

    @PostMapping
    public ResponseEntity<VentasResponseDto> crear(
            @Valid @RequestBody VentaRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ventaService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentasResponseDto> update(
            @Valid @RequestBody VentaRequestDto dto,
            @PathVariable Long id) {

        return ResponseEntity.ok(ventaService.actualizar(dto, id));
    }

    @GetMapping
    public ResponseEntity<List<VentasResponseDto>> listar() {

        return ResponseEntity.ok(ventaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentasResponseDto> buscarId(
            @PathVariable Long id) {

        return ResponseEntity.ok(ventaService.buscarId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        ventaService.eliminar(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/cliente/{cliente}")
    public ResponseEntity<List<VentasResponseDto>> filtrarPorCliente(
            @PathVariable Long cliente) {

        return ResponseEntity.ok(
                ventaService.filtrarPorCliente(cliente));
    }

    @GetMapping("/total-mayor")
    public ResponseEntity<List<VentasResponseDto>> filtrarTotalMayorQue(
            @RequestParam BigDecimal total) {

        return ResponseEntity.ok(
                ventaService.filtrarTotalMayorQue(total));
    }

    @GetMapping("/total-entre")
    public ResponseEntity<List<VentasResponseDto>> filtrarTotalEntre(
            @RequestParam BigDecimal total1,
            @RequestParam BigDecimal total2) {

        return ResponseEntity.ok(
                ventaService.filtrarTotalEntre(total1, total2));
    }

    @GetMapping("/contar/{cliente}")
    public ResponseEntity<Long> contarVentasPorCliente(
            @PathVariable Long cliente) {

        return ResponseEntity.ok(
                ventaService.contarVentasPorCliente(cliente));
    }

    @GetMapping("/total-ventas")
    public ResponseEntity<BigDecimal> sumarTotalVentas() {

        return ResponseEntity.ok(
                ventaService.sumarTotalVentas());
    }
}