package com.duoc.mscompras.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.duoc.mscompras.model.Compra;

public record BoletaMensaje (
        Long numeroResumen,
        String usuarioId,
        String nombreCliente,
        String emailCliente,
        String nombreEvento,
        LocalDate fechaEvento,
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal precioTotal,
        LocalDateTime fechaCompra
) {
    
    public static BoletaMensaje desde(Compra compra) {
        return new BoletaMensaje(
                compra.getId(), compra.getUsuarioId(),
                compra.getNombreCliente(), compra.getEmailCliente(),
                compra.getEvento().getNombre(), compra.getEvento().getFecha(),
                compra.getCantidad(), compra.getPrecioUnitario(),
                compra.getPrecioTotal(), compra.getFechaCompra());
    }
    
}
