package com.duoc.msresumenes.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "resumen_compra")
@Getter
@Setter
@NoArgsConstructor
public class ResumenCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Número de la compra en ms-compras. unique = la misma boleta no se guarda 2 veces
    @Column(name = "numero_resumen", nullable = false, unique = true)
    private Long numeroResumen;

    // Dueño (oid del token) para que el cliente solo ve los suyos
    @Column(name = "usuario_id", nullable = false, length = 64)
    private String usuarioId;

    @Column(name = "nombre_cliente", nullable = false, length = 100)
    private String nombreCliente;

    @Column(name = "email_cliente", nullable = false, length = 150)
    private String emailCliente;

    @Column(name = "nombre_evento", nullable = false, length = 150)
    private String nombreEvento;

    @Column(name = "fecha_evento", nullable = false)
    private LocalDate fechaEvento;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    @Column(name = "precio_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal precioTotal;

    @Column(name = "fecha_compra", nullable = false)
    private LocalDateTime fechaCompra;

    // Cuándo llegó por la cola (muestra que es asíncrono)
    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;
}