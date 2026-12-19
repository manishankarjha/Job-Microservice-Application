package com.mani.companyms.company.messaging;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfiguration {

    @Bean
    public Queue companyRatingQueue(){                              //this method will create a queue
        return new Queue("companyRatingQueue");
    }

    @Bean
    public MessageConverter jsonMessageConverter(){                //this method will convert the message into JSON format(serializing) and then from JSON back to Java objects or message(deserializing)
        return new Jackson2JsonMessageConverter();                 //to convert messages to and from JSON format
    }

    @Bean
    public RabbitTemplate rabbitTemplate(final ConnectionFactory connectionFactory){      //this method will give an instance of RabbitTemplate; which is a Helper class
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);            //RabbitTemplate class   handles the creation and release of resources when sending messages to or receiving messages from RabbitMQ
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }
}
