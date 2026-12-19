package com.mani.jobms.job;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    @Bean
    @LoadBalanced                         //this annotation configures the RestTemplate to use Load Balancer client under the hood & this is the client that is capable of using service ID's registered with Eureka to locate the services. Also, this annotation allows Spring cloud to create a proxy for the RestTemplate that is intelligent enough to understand the service Id's from Eureka & to load balance the request across instances of different microservices or across instances of a particular service
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
}
