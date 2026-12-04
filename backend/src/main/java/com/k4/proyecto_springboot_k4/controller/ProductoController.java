package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.ActualizarNombreProductoDto;
import com.k4.proyecto_springboot_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_springboot_k4.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController //permite gestionar las solicitudes http.
@RequestMapping("/api/producto")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(
            @Valid @RequestBody ProductoRequestDto dto,
            @PathVariable Long id) {

        return ResponseEntity.ok()
                .body(productoService.actualizar(dto, id));
    }

    @Operation(
            summary = "crear nuevo producto",
            description = "crea un nuevo producto"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "PRODUCTO CREADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVALIDOS, REVISA EL @VALID(DTO)"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR, CONTACTA AL TÉCNICO"),
            }
    )
    @PostMapping
    public ResponseEntity<ProductoResponseDto> crear(
            @Valid @RequestBody ProductoRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoService.guardar(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> listar() {

        return ResponseEntity.ok(productoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> buscarId(
            @PathVariable Long id) {

        return ResponseEntity.ok(productoService.buscarId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        productoService.eliminar(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{id}/nombre")
    public ResponseEntity<ProductoResponseDto> actualizarSoloNombre(
            @PathVariable Long id,
            @RequestBody @Valid ActualizarNombreProductoDto dto) {

        return ResponseEntity.ok(
                productoService.actualizarNombre(id, dto.nombre()));
    }

    // USANDO REQUEST PARAMS
    // http://localhost:8080/api/producto/precioCompra?precio=90000
    @GetMapping("/precioCompra")
    public ResponseEntity<List<ProductoResponseDto>> buscarPrecioCompraMayorQue(@RequestParam BigDecimal precio) {
        return ResponseEntity.ok(productoService.filtrarPrecioCompraMayorQue(precio));
    }

    // http://localhost:8080/api/producto/filtroVariado?nombre=Laptop&precioVenta=97000&marca=hp
    @GetMapping("/filtroVariado")
    public ResponseEntity<List<ProductoResponseDto>> buscarNombrePrecioVentaMarca(
            @RequestParam String nombre,
            @RequestParam BigDecimal precioVenta,
            @RequestParam String marca) {

        return ResponseEntity.ok(productoService.filtrarNombrePrecioVentaMarca(nombre, precioVenta, marca));
    }
}

