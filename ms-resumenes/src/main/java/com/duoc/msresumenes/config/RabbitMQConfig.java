package com.duoc.msresumenes.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class RabbitMQConfig {
    
    // El mismo nombre de cola que usa ms-compras (el "contrato")
    public static final String COLA = "boletas.queue";

    // Se declara también aquí si ms-resumenes levanta primero, la cola igual existe
    @Bean
    public Queue colaBoletas() {
        return new Queue(COLA, true);
    }

    // La boleta llega en JSON y se convierte sola a BoletaMensaje
    @Bean
    public MessageConverter convertidorJson() {
        return new JacksonJsonMessageConverter();
    }    
}
