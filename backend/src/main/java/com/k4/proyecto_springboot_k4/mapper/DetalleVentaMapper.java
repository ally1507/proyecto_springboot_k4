package com.k4.proyecto_springboot_k4.mapper;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoDetalleResponseDto;
import com.k4.proyecto_springboot_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_springboot_k4.model.DetalleVenta;
import com.k4.proyecto_springboot_k4.model.Producto;
import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class DetalleVentaMapper {

    // DTO -> ENTIDAD (el producto y la venta se buscan antes, por sus ids)
    public DetalleVenta dtoToEntity(DetalleVentaRequestDto dto, Producto producto, Venta venta) {
        if (dto == null) return null;
        DetalleVenta d = new DetalleVenta();
        d.setCantidad(dto.cantidad());
        d.setSubtotal(dto.subtotal());
        d.setProducto(producto);
        d.setVenta(venta);
        return d;
    }

    // ENTIDAD -> DTO
    public DetalleVentaResponseDto entityToDto(DetalleVenta detalle,
                                               ProductoDetalleResponseDto productoDto,
                                               VentasResponseDto ventaDto) {
        if (detalle == null) return null;
        return new DetalleVentaResponseDto(
                detalle.getId(),
                detalle.getCantidad(),
                detalle.getSubtotal(),
                productoDto,
                ventaDto);
    }

    // ACTUALIZAR una entidad que ya existe
    public void updateEntityFromDto(DetalleVenta detalle, DetalleVentaRequestDto dto,
                                    Producto producto, Venta venta) {
        if (dto == null || detalle == null) return;
        detalle.setCantidad(dto.cantidad());
        detalle.setSubtotal(dto.subtotal());
        detalle.setProducto(producto);
        detalle.setVenta(venta);
    }
}