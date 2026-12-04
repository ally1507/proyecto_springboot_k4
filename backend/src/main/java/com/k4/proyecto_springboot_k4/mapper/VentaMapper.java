package com.k4.proyecto_springboot_k4.mapper;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentasResponseDto;
import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class VentaMapper {

    // DTO -> ENTIDAD
    public Venta dtoToEntity(VentaRequestDto dto) {
        if (dto == null) return null;
        Venta v = new Venta();
        v.setTotal(dto.total());
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
        return v;
    }

    // ENTIDAD -> DTO
    public VentasResponseDto entityToDto(Venta venta) {
        if (venta == null) return null;
        return new VentasResponseDto(
                venta.getId(),
                venta.getTotal(),
                venta.getCliente(),
                venta.getVueltos());
    }

    // ACTUALIZAR una entidad que ya existe
    public void updateEntityFromDto(VentaRequestDto dto, Venta v) {
        if (dto == null || v == null) return;
        v.setTotal(dto.total());
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
    }
}