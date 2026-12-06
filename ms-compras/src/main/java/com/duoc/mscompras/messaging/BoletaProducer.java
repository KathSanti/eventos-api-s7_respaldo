package com.duoc.mscompras.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.duoc.mscompras.config.RabbitMQConfig;
import com.duoc.mscompras.dto.BoletaMensaje;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoletaProducer {

    private static final Logger log = LoggerFactory.getLogger(BoletaProducer.class);

    private final RabbitTemplate rabbitTemplate;   

    // Envía la boleta al exchange; la routing key decide a qué cola llega
    public void enviar(BoletaMensaje boleta) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, boleta);
        log.info("Boleta N° {} enviada a la cola {}", boleta.numeroResumen(), RabbitMQConfig.COLA);
    }
}