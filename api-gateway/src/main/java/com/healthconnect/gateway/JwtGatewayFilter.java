package com.healthconnect.gateway;
import com.healthconnect.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtGatewayFilter implements GlobalFilter, Ordered {
 @Value("${app.jwt.secret}") private String secret;
 @Override public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
  String path=exchange.getRequest().getURI().getPath();
  if(path.startsWith("/auth/")
		  || path.equals("/doctor-auth/login")
	        || path.equals("/")
	        || path.equals("/index.html")
	        || path.startsWith("/css/")
	        || path.startsWith("/js/")
	        || path.startsWith("/images/")
	        || path.equals("/favicon.ico")) {
	    return chain.filter(exchange);
	}
  String header=exchange.getRequest().getHeaders().getFirst("Authorization");
  if(header==null || !header.startsWith("Bearer ") || !JwtUtil.isValid(header.substring(7),secret)) {
   exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
   return exchange.getResponse().setComplete();
  }
  return chain.filter(exchange);
 }
 @Override public int getOrder(){return -100;}
}
