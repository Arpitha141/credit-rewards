package com.ces.gateway.filter;

import java.nio.charset.StandardCharsets;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

public class RateLimitResponseFilter implements GlobalFilter{

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		// TODO Auto-generated method stub
		return chain.filter(exchange).then(Mono.defer(() ->{
			if(exchange.getResponse().getStatusCode() == HttpStatus.TOO_MANY_REQUESTS) {
				exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
				
				String body = """ 
						{
							"status" : 429,
							"error" : "TOO_MANY_REQUESTS",
							"message": "Rate limit exceeded. Please retry after sometime."
						}
						""";
				
				org.springframework.core.io.buffer.DataBuffer buffer = exchange.getResponse()
										.bufferFactory()
										.wrap(body.getBytes(StandardCharsets.UTF_8));
				
				return exchange.getResponse().writeWith(Mono.just(buffer));
			}
			
			return Mono.empty();
			
	}));
	}

}
