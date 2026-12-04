package com.k4.proyecto_springboot_k4.mapper;

import com.k4.proyecto_springboot_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoDetalleResponseDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_springboot_k4.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    // DTO -> ENTIDAD
    public Producto dtoToEntity(ProductoRequestDto dto) {
        if (dto == null) return null;
        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setMarca(dto.marca());
        p.setPrecioCompra(dto.precioCompra());
        p.setPrecioVenta(dto.precioVenta());
        p.setStock(dto.stock());
        return p;
    }

    // ENTIDAD -> DTO
    public ProductoResponseDto entityToDto(Producto producto) {
        if (producto == null) return null;
        return new ProductoResponseDto(
                producto.getId(),
                producto.getNombre(),
                producto.getMarca(),
                producto.getPrecioCompra(),
                producto.getPrecioVenta(),
                producto.getStock());
    }

    // ENTIDAD -> DTO resumido (se usa dentro del detalle de venta)
    public ProductoDetalleResponseDto entityToDetalleDto(Producto producto) {
        if (producto == null) return null;
        return new ProductoDetalleResponseDto(
                producto.getId(),
                producto.getNombre(),
                producto.getMarca(),
                producto.getPrecioVenta());
    }

    // ACTUALIZAR una entidad que ya existe
    public void updateEntityFromDto(ProductoRequestDto dto, Producto p) {
        if (dto == null || p == null) return;
        p.setNombre(dto.nombre());
        p.setMarca(dto.marca());
        p.setPrecioCompra(dto.precioCompra());
        p.setPrecioVenta(dto.precioVenta());
        p.setStock(dto.stock());
    }
}