package com.duoc.mscompras.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class RabbitMQConfig {

    //Creamos la variables de contrato ms-resumenes también los usa 

    public static final String EXCHANGE = "compras.exchange";
    public static final String COLA = "boletas.queue";
    public static final String ROUTING_KEY = "boleta.creada";

    //El directorio de exchange recibirá la boleta y la envirá según la llave de su ruta 
    @Bean 
    public DirectExchange comprasExchange() {
        return new DirectExchange(EXCHANGE);
    }

    // Cola dirable, no se pierde si se reinicia el broker de RabbitMQ
    @Bean
    public Queue colaBoletas() {
        return new Queue(COLA, true);
    }

    // Binding: une el exchange con la cola. Lo que llegue con la key "boleta.creada" va a "boletas.queue"
    @Bean
    public Binding bindingBoletas(Queue colaBoletas, DirectExchange comprasExchange) {
        return BindingBuilder.bind(colaBoletas).to(comprasExchange).with(ROUTING_KEY);
    }

    // Configuramos el convertidor de JSON sin el solo se envían bytes
    @Bean
    public MessageConverter convertidorJson() {
        return new JacksonJsonMessageConverter();
    }
    
}
