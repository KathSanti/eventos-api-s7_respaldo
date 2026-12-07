package com.duoc.msresumenes.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.duoc.msresumenes.model.ResumenCompra;

public record ResumenResponse(
        Long numeroResumen,
        String nombreCliente,
        String emailCliente,
        String nombreEvento,
        LocalDate fechaEvento,
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal precioTotal,
        LocalDateTime fechaCompra,
        LocalDateTime fechaRegistro
) {
    public static ResumenResponse desde(ResumenCompra r) {
        return new ResumenResponse(
                r.getNumeroResumen(), r.getNombreCliente(), r.getEmailCliente(),
                r.getNombreEvento(), r.getFechaEvento(), r.getCantidad(),
                r.getPrecioUnitario(), r.getPrecioTotal(),
                r.getFechaCompra(), r.getFechaRegistro());
    }
}