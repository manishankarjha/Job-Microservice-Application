package com.mani.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.netty.http.client.HttpClient;
import io.netty.resolver.DefaultAddressResolverGroup;

@Configuration
public class HttpClientConfig {

    // Custom HttpClient bean for DNS resolution
    @Bean
    public HttpClient httpClient() {
        return HttpClient.create().resolver(DefaultAddressResolverGroup.INSTANCE);
    }
}


/*
->Why Add This Bean?
The custom HttpClient bean with DefaultAddressResolverGroup.INSTANCE sets up a non-caching DNS resolver, which can be useful in environments
 where DNS names frequently change or where you're facing DNS resolution issues (like in your case with the UnknownHostException).

Without adding this bean we were getting errors when using LOAD BALANCED(lb) instead of http, i.e. "lb://JOBMS-PROD". The error was:

java.net.UnknownHostException: Failed to resolve 'LAPTOP-MV7S5RVI.mshome.net' [A(1)]
	at io.netty.resolver.dns.DnsResolveContext.finishResolve(DnsResolveContext.java:1151) ~[netty-resolver-dns-4.1.113.Final.jar:4.1.113.Final]
	Suppressed: reactor.core.publisher.FluxOnAssembly$OnAssemblyException:
Error has been observed at the following site(s):
	*__checkpoint ⇢ org.springframework.cloud.gateway.filter.WeightCalculatorWebFilter [DefaultWebFilterChain]
	*__checkpoint ⇢ HTTP GET "/jobs" [ExceptionHandlingWebHandler]


->Important: Ensure Reactor Netty Usage in Gateway
If you are using this HttpClient in a Spring Cloud Gateway project, the framework automatically uses the Reactor Netty library to handle
 HTTP requests. The HttpClient bean you define will be used by the gateway to handle requests to backend services (like lb://JOBMS-PROD).
*/
