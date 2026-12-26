
package com.bhoj.portfolio.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Bhoj GC Portfolio",
        version = "v1",
        description = "Open API Documentation for Bhoj GC Portfolio",
        termsOfService = "Terms Of Service",
        contact = @Contact(
            name = "Bhoj GC",
            email = "gcbhoj@gmail.com",
            url = "https://bhojgc.vercel.app/"
        ),
        license = @License(
            name = "License Name"
        )
    ),
    servers = {
        @Server(
            description = "Local Environment",
            url = "http://localhost:8080"
        ),
        @Server(
            description = "Production Environment",
            url = "https://portfolio-backend-38ts.onrender.com"
        )
    }

)
public class APIConfig {
	
    /*
     * For Application layer security we will implement symmetric authentication with private and public key
     * 
     * For API testing we will be using UUID
     * 
     * For login and others we will be implementing JWT
     * */

}
