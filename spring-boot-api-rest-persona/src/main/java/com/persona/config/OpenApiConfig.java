package com.persona.config;

import org.springframework.context.annotation.Configuration;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;

@Configuration
@OpenAPIDefinition(info = @Info (
		title = "API V1 DE PERSONAS, CRUD.",
		version = "1.0",
		description = "Documentación de API REST para gestion de Personas."
		+ "Incluye ENDPOINTS/RECURSOS PARA AGREGAR, CONSULTAR, ELIMINA, MODIFICAR",
		contact = @Contact(
				name = "Soporte Técnico - Empresa xxxxxxxxxxx",
				email = "soportete@nombrempresa.com",
				url = "https://empresa.com"
		),
license = @License(
		name = "Licencia Propietaria de Nombre Emoresa",
		url = "https://empresa.com/licencia"
		)
),
servers = {
		@Server(url = "http://localhost:7575",
				description = "Operaciones locales de Personas"),
		@Server(url = "http://api.empresa.com",
		description = "Operaciones en Produccion de Personas")
		
},
tags = {
		@Tag(name = "Personas",
				description = "Operaciones de Gestión de Personas")
}, 
security = {
		@SecurityRequirement(name = "bearerAuth")
}
)
@SecurityScheme(
		name = "bearerAuth",
		type = SecuritySchemeType.HTTP,
		scheme = "bearer",
		bearerFormat = "JWT"
		)
public class OpenApiConfig {

	
}
