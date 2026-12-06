# ms-resumenes (por construir en el sprint)


[← Volver al README principal](../README.md)

## Qué va a hacer

- **Consumidor:** escucha la cola de RabbitMQ y recibe la boleta que envía ms-compras.
- **Guarda** cada resumen en una tabla nueva (`RESUMEN_COMPRA`) de una base de datos.
- **Endpoints GET** para ver los resúmenes en Postman, con la misma seguridad que ms-compras:
  token de Entra ID, `@PreAuthorize` por rol y el cliente solo ve los suyos.

## Estructura sugerida (por capas, igual que ms-compras)

```text
ms-resumenes/src/main/java/com/duoc/msresumenes/
├── config/        ← conexión con RabbitMQ (cola, exchange, binding)
├── messaging/     ← el listener (consumidor)
├── controller/    ← endpoints GET
├── service/
├── repository/
├── model/         ← entidad ResumenCompra (tabla RESUMEN_COMPRA)
├── dto/           ← el mensaje (boleta) que llega por la cola
├── security/      ← copia de SecurityConfig y UsuarioActual
└── exception/
```

Puerto: **8082**.
