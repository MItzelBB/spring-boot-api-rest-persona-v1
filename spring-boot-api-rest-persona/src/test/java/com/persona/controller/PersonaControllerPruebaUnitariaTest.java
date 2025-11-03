package com.persona.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

/*
 * mockmvc es un marco de pruebas 
 * 
 * mockito framework de pruebas unitarias que permite crear objetos simulados
 */
@WebMvcTest(PersonaController.class)
public class PersonaControllerPruebaUnitariaTest {
	
	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@Autowired
	private IPersonaService service;
	
	@TestConfiguration
	static class TestConfig {
		@Bean
		IPersonaService personaService() {
			return Mockito.mock(IPersonaService.class);
		}
	}
	
	/*  reglas prubas unitarias
	 * 1 debe existir el metodo test o testConfig
	 * 2 todos los metodos deben llevar la anotacion @Test
	 * 3 el nombre de todos los metodos deben comenzar con la palabra test
	 */
	
	@Test
	void testListPersonas() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("VIVIANA");
		p1.setTelefono("241-454-78-12");
		
		Persona p2 = new Persona();
		p2.setId(3);
		p2.setNombre("LEONCIO");
		p2.setTelefono("241-852-14-79");
		
		Mockito.when(service.listPersonas()).thenReturn(Arrays.asList(p1,p2));
		
		mockMvc.perform(get("/personas/listar"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$[0].nombre").value("VIVIANA"))
		.andExpect(jsonPath("$[0].telefono").value("241-454-78-12"))
		.andExpect(jsonPath("$[1].nombre").value("LEONCIO"))
		.andExpect(jsonPath("$[1].telefono").value("241-852-14-79"));
	}

	
	@Test
	void testAgregarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("VIVIANA");
		p1.setTelefono("241-454-78-12");
		
		Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);
		mockMvc.perform(post("/personas")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(p1)))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.nombre").value("VIVIANA"))
		.andExpect(jsonPath("$.telefono").value("241-454-78-12"));
	}
	
	@Test
	void testGetPersonaById() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("VIVIANA");
		p1.setTelefono("241-454-78-12");
		
		Mockito.when(service.getPersonasById(2)).thenReturn(Optional.of(p1));
		
		mockMvc.perform(get("/personas/2"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.nombre").value("VIVIANA"))
		.andExpect(jsonPath("$.telefono").value("241-454-78-12"));	
	}
	
	
	@Test
	void testGetPersonaByIdNotFound() throws Exception{
		Mockito.when(service.getPersonasById(22)).thenReturn(Optional.empty());
		
		mockMvc.perform(get("/personas/22"))
		.andExpect(status().isNotFound());
	}
	
	
	
	@Test
	void testModificarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("VIVIANA 2");
		p1.setTelefono("241-454-78-13");
		
		Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);
		
		mockMvc.perform(put("/personas/2")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(p1)))
		
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.nombre").value("VIVIANA 2"))
		.andExpect(jsonPath("$.telefono").value("241-454-78-13"));
	}
	
	
	
	@Test
	void testEliminarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("VIVIANA 2");
		p1.setTelefono("241-454-78-13");
		
		Mockito.when(service.getPersonasById(2)).thenReturn(Optional.of(p1));
		
		mockMvc.perform(delete("/personas/2"))
		.andExpect(status().isOk());
		
	}
	
	@Test
	void testEliminarPersonaNotFound() throws Exception{
		Mockito.when(service.getPersonasById(2)).thenReturn(Optional.empty());
		
		mockMvc.perform(delete("/personas/2"))
		.andExpect(status().isNotFound());
	}
}

