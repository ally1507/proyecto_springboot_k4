package com.k4.proyecto_springboot_k4.service.impl;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_springboot_k4.mapper.VentaMapper;
import com.k4.proyecto_springboot_k4.model.Venta;
import com.k4.proyecto_springboot_k4.repository.VentaRepository;
import com.k4.proyecto_springboot_k4.repository.DetalleVentaRepository;
import com.k4.proyecto_springboot_k4.service.VentaService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final VentaMapper ventaMapper;
    private final DetalleVentaRepository detalleVentaRepository;

    @Override
    public VentasResponseDto guardar(VentaRequestDto dto) {
        Venta venta = ventaMapper.dtoToEntity(dto);
        Venta ventaGuardada = ventaRepository.save(venta);
        return ventaMapper.entityToDto(ventaGuardada);
    }

    @Override
    public VentasResponseDto actualizar(VentaRequestDto dto, Long id) {
        Venta ventaDB = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        ventaMapper.updateEntityFromDto(dto, ventaDB);

        Venta ventaActualizada = ventaRepository.save(ventaDB);

        return ventaMapper.entityToDto(ventaActualizada);
    }

    @Override
    public List<VentasResponseDto> listar() {
        return ventaRepository.findAll().stream()
                .map(ventaMapper::entityToDto)
                .toList();
    }

    @Override
    public VentasResponseDto buscarId(Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        return ventaMapper.entityToDto(venta);
    }

    @Override
    public void eliminar(Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta a eliminar no encontrada"));

        if (detalleVentaRepository.existsByVentaId(id)) {
            throw new RuntimeException("No se puede eliminar una venta con detalles asociados");
        }

        ventaRepository.delete(venta);
    }

    @Override
    public List<VentasResponseDto> filtrarPorCliente(Long cliente) {
        return ventaRepository.findByCliente(cliente).stream()
                .map(ventaMapper::entityToDto)
                .toList();
    }

    @Override
    public List<VentasResponseDto> filtrarTotalMayorQue(BigDecimal total) {
        return ventaRepository.findByTotalGreaterThan(total).stream()
                .map(ventaMapper::entityToDto)
                .toList();
    }

    @Override
    public List<VentasResponseDto> filtrarTotalEntre(
            BigDecimal total1, BigDecimal total2) {

        return ventaRepository.findByTotalBetween(total1, total2).stream()
                .map(ventaMapper::entityToDto)
                .toList();
    }

    @Override
    public Long contarVentasPorCliente(Long cliente) {
        return ventaRepository.countByCliente(cliente);
    }

    @Override
    public BigDecimal sumarTotalVentas() {
        return ventaRepository.sumarTotalVentas();
    }
}