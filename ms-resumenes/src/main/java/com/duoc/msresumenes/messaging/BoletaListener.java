package com.duoc.msresumenes.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.duoc.msresumenes.config.RabbitMQConfig;
import com.duoc.msresumenes.dto.BoletaMensaje;
import com.duoc.msresumenes.service.ResumenService;

import lombok.RequiredArgsConstructor;

// Como consumidor escucha la cola todo el tiempo lo activa RabbitMQ
@Component
@RequiredArgsConstructor
public class BoletaListener {

    private static final Logger log = LoggerFactory.getLogger(BoletaListener.class);

    private final ResumenService resumenService;

    @RabbitListener(queues = RabbitMQConfig.COLA)
    public void recibir(BoletaMensaje boleta) {
        log.info("Boleta N° {} recibida desde la cola", boleta.numeroResumen());
        resumenService.guardar(boleta);
    }
}