package com.k4.proyecto_springboot_k4.service;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentasResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface VentaService {

    VentasResponseDto guardar(VentaRequestDto dto);

    VentasResponseDto actualizar(VentaRequestDto dto, Long id);

    List<VentasResponseDto> listar();

    VentasResponseDto buscarId(Long id);

    void eliminar(Long id);

    List<VentasResponseDto> filtrarPorCliente(Long cliente);

    List<VentasResponseDto> filtrarTotalMayorQue(BigDecimal total);

    List<VentasResponseDto> filtrarTotalEntre(BigDecimal total1, BigDecimal total2);

    Long contarVentasPorCliente(Long cliente);

    BigDecimal sumarTotalVentas();
}