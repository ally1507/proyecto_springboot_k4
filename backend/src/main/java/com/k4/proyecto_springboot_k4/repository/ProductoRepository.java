package com.k4.proyecto_springboot_k4.repository;

import com.k4.proyecto_springboot_k4.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByPrecioCompraGreaterThan(BigDecimal valor);

    List<Producto> findByNombreAndPrecioVentaGreaterThanAndMarcaIgnoreCase(String nombre, BigDecimal precio, String marca);

    Long countByMarca(String nombre);

    @Query("SELECT p FROM Producto p where p.precioVenta= :precio")
    List<Producto> buscarPrecioVenta(@Param("precio") BigDecimal precio);

    List<Producto> findByPrecioVentaBetween(BigDecimal precio1, BigDecimal precio2);
}