package com.cognizant.agrilink.gateway.config;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.filter.CircuitBreakerFilterFunctions.circuitBreaker;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

import java.net.URI;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

/**
 * Dynamic, Eureka-based load-balanced routing with circuit breaker fallbacks.
 */
@Configuration
public class GatewayRoutesConfig {

	@Bean
	public RouterFunction<ServerResponse> iamRoute() {
		return route("iam-service")
				.route(path("/agriLink/**"), http())
				.filter(circuitBreaker("iamServiceCircuit", URI.create("forward:/fallback")))
				.before(uri("lb://iam-service"))
				.build();
	}

	@Bean
	public RouterFunction<ServerResponse> farmerRoute() {
		return route("farmer-service")
				.route(path("/agrilink/farmer/**"), http())
				.filter(circuitBreaker("farmerServiceCircuit", URI.create("forward:/fallback")))
				.before(uri("lb://farmer-service"))
				.build();
	}

	@Bean
	public RouterFunction<ServerResponse> cropRoute() {
		return route("crop-service")
				.route(path("/agrilink/crop/**"), http())
				.filter(circuitBreaker("cropServiceCircuit", URI.create("forward:/fallback")))
				.before(uri("lb://crop-service"))
				.build();
	}

	@Bean
	public RouterFunction<ServerResponse> inputRoute() {
		return route("input-service")
				.route(path("/agrilink/input/**"), http())
				.filter(circuitBreaker("inputServiceCircuit", URI.create("forward:/fallback")))
				.before(uri("lb://input-service"))
				.build();
	}

	@Bean
	public RouterFunction<ServerResponse> subsidyRoute() {
		return route("subsidy-service")
				.route(path("/agrilink/subsidy/**"), http())
				.filter(circuitBreaker("subsidyServiceCircuit", URI.create("forward:/fallback")))
				.before(uri("lb://subsidy-service"))
				.build();
	}

	@Bean
	public RouterFunction<ServerResponse> produceRoute() {
		return route("produce-service")
				.route(path("/agrilink/produce/**"), http())
				.filter(circuitBreaker("produceServiceCircuit", URI.create("forward:/fallback")))
				.before(uri("lb://produce-service"))
				.build();
	}

	@Bean
	public RouterFunction<ServerResponse> reportRoute() {
		return route("report-service")
				.route(path("/agrilink/report/**"), http())
				.filter(circuitBreaker("reportServiceCircuit", URI.create("forward:/fallback")))
				.before(uri("lb://report-service"))
				.build();
	}

	@Bean
	public RouterFunction<ServerResponse> notificationRoute() {
		return route("notification-service")
				.route(path("/agrilink/notification/**"), http())
				.filter(circuitBreaker("notificationServiceCircuit", URI.create("forward:/fallback")))
				.before(uri("lb://notification-service"))
				.build();
	}
}
