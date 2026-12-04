package com.k4.proyecto_springboot_k4.service.impl;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoDetalleResponseDto;
import com.k4.proyecto_springboot_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_springboot_k4.mapper.DetalleVentaMapper;
import com.k4.proyecto_springboot_k4.mapper.ProductoMapper;
import com.k4.proyecto_springboot_k4.mapper.VentaMapper;
import com.k4.proyecto_springboot_k4.model.DetalleVenta;
import com.k4.proyecto_springboot_k4.model.Producto;
import com.k4.proyecto_springboot_k4.model.Venta;
import com.k4.proyecto_springboot_k4.repository.DetalleVentaRepository;
import com.k4.proyecto_springboot_k4.repository.ProductoRepository;
import com.k4.proyecto_springboot_k4.repository.VentaRepository;
import com.k4.proyecto_springboot_k4.service.DetalleVentaService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleVentaServiceImpl implements DetalleVentaService {

    private final DetalleVentaRepository detalleVentaRepository;
    private final DetalleVentaMapper detalleVentaMapper;
    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    private final VentaMapper ventaMapper;

    @Override
    public DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto) {

        Producto producto = productoRepository.findById(dto.productoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Venta venta = ventaRepository.findById(dto.ventaId())
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        DetalleVenta detalleVenta =
                detalleVentaMapper.dtoToEntity(dto, producto, venta);

        DetalleVenta detalleVentaInsertado =
                detalleVentaRepository.save(detalleVenta);

        ProductoDetalleResponseDto dtoProducto =
                productoMapper.entityToDetalleDto(detalleVentaInsertado.getProducto());

        VentasResponseDto dtoVenta =
                ventaMapper.entityToDto(detalleVentaInsertado.getVenta());

        return detalleVentaMapper.entityToDto(
                detalleVentaInsertado, dtoProducto, dtoVenta);
    }

    @Override
    public DetalleVentaResponseDto actualizar(DetalleVentaRequestDto dto, Long id) {

        DetalleVenta detalleVentaDB = detalleVentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle no existe"));

        Producto productoNew = productoRepository.findById(dto.productoId())
                .orElseThrow(() -> new RuntimeException("Producto a actualizar no existe"));

        Venta ventaNew = ventaRepository.findById(dto.ventaId())
                .orElseThrow(() -> new RuntimeException("Venta a actualizar no existe"));

        detalleVentaMapper.updateEntityFromDto(
                detalleVentaDB, dto, productoNew, ventaNew);

        DetalleVenta detalleVentaActualizado =
                detalleVentaRepository.save(detalleVentaDB);

        return detalleVentaMapper.entityToDto(
                detalleVentaActualizado,
                productoMapper.entityToDetalleDto(productoNew),
                ventaMapper.entityToDto(ventaNew));
    }

    @Override
    public void eliminar(Long id) {

        DetalleVenta detalleVentaDB = detalleVentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle a eliminar no existe"));

        detalleVentaRepository.delete(detalleVentaDB);
    }

    @Override
    public List<DetalleVentaResponseDto> listar() {

        return detalleVentaRepository.findAll().stream()
                .map(dv -> detalleVentaMapper.entityToDto(
                        dv,
                        productoMapper.entityToDetalleDto(dv.getProducto()),
                        ventaMapper.entityToDto(dv.getVenta())))
                .toList();
    }

    @Override
    public DetalleVentaResponseDto buscarId(Long id) {

        DetalleVenta detalleVentaDB = detalleVentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle no existe"));

        return detalleVentaMapper.entityToDto(
                detalleVentaDB,
                productoMapper.entityToDetalleDto(detalleVentaDB.getProducto()),
                ventaMapper.entityToDto(detalleVentaDB.getVenta()));
    }
}