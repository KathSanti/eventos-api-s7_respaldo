package com.duoc.msresumenes.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.duoc.msresumenes.dto.BoletaMensaje;
import com.duoc.msresumenes.dto.ResumenResponse;
import com.duoc.msresumenes.exception.ApiException;
import com.duoc.msresumenes.model.ResumenCompra;
import com.duoc.msresumenes.repository.ResumenCompraRepository;
import com.duoc.msresumenes.security.UsuarioActual;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResumenService {

    private static final Logger log = LoggerFactory.getLogger(ResumenService.class);

    private final ResumenCompraRepository resumenRepository;

    // Lo llama el listener cada vez que llega una boleta
    @Transactional
    public void guardar(BoletaMensaje boleta) {
        if (resumenRepository.existsByNumeroResumen(boleta.numeroResumen())) {
            log.warn("La boleta N° {} ya estaba guardada: se ignora", boleta.numeroResumen());
            return;   // RabbitMQ puede entregar un mensaje 2 veces: no se duplica
        }
        ResumenCompra resumen = new ResumenCompra();
        resumen.setNumeroResumen(boleta.numeroResumen());
        resumen.setUsuarioId(boleta.usuarioId());
        resumen.setNombreCliente(boleta.nombreCliente());
        resumen.setEmailCliente(boleta.emailCliente());
        resumen.setNombreEvento(boleta.nombreEvento());
        resumen.setFechaEvento(boleta.fechaEvento());
        resumen.setCantidad(boleta.cantidad());
        resumen.setPrecioUnitario(boleta.precioUnitario());
        resumen.setPrecioTotal(boleta.precioTotal());
        resumen.setFechaCompra(boleta.fechaCompra());
        resumen.setFechaRegistro(LocalDateTime.now());

        resumenRepository.save(resumen);
        log.info("Resumen N° {} guardado en resumenes_db", boleta.numeroResumen());
    }

    // solo cliente ve los suyos. ADMIN puede vertodos
    @Transactional(readOnly = true)
    public List<ResumenResponse> listar(UsuarioActual usuario) {
        List<ResumenCompra> resumenes = usuario.esAdmin()
                ? resumenRepository.findAll()
                : resumenRepository.findByUsuarioId(usuario.id());
        return resumenes.stream().map(ResumenResponse::desde).toList();
    }

    // Un resumen por número. Si es de otra persona -> 403
    @Transactional(readOnly = true)
    public ResumenResponse obtener(Long numero, UsuarioActual usuario) {
        ResumenCompra resumen = resumenRepository.findByNumeroResumen(numero)
                .orElseThrow(() -> ApiException.noEncontrado("No existe el resumen N° " + numero));

        if (!usuario.esAdmin() && !usuario.id().equals(resumen.getUsuarioId())) {
            throw ApiException.prohibido("El resumen N° " + numero + " no te pertenece");
        }
        return ResumenResponse.desde(resumen);
    }
}