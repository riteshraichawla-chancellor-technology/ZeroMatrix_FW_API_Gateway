package com.zeromatrix.microservices.api.gateway.appn;

import org.springframework.boot.SpringApplication;

public class TestZeroMatrixApiGatewayMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.from(ZeroMatrixAPIGatewayMicroserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
