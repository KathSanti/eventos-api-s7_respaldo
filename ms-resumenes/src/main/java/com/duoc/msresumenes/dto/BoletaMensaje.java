package com.duoc.msresumenes.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record BoletaMensaje(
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
) {}