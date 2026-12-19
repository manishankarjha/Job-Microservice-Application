package com.mani.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import reactor.netty.http.client.HttpClient;
import io.netty.resolver.DefaultAddressResolverGroup;

@SpringBootApplication
public class GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

//	// Custom HttpClient bean for DNS resolution - We cn also add bean here in the Main Application class
//	@Bean
//	public HttpClient httpClient() {
//		return HttpClient.create().resolver(DefaultAddressResolverGroup.INSTANCE);
//	}
}
