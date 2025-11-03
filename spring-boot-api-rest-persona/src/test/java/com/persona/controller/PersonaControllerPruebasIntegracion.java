package com.persona.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;


@SpringBootTest
@AutoConfigureMockMvc 
public class PersonaControllerPruebasIntegracion {
	
	@Autowired
	private MockMvc mockMvc;
	
	@BeforeEach
	public void setup() {
		
	}
	
	/*
	@Test
	public void testListarPersonas() throws Exception{
	
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/listar"))
		.andExpect(status().isOk())
		.andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
		.andExpect(MockMvcResultMatchers.jsonPath("$").isNotEmpty());
		
	}
	
	
	@Test
	public void testAgregarPersona() throws Exception{
		Persona persona = new Persona();
		persona.setNombre("VIVIANA");
		persona.setTelefono("241-454-78-12");
		
		mockMvc.perform(MockMvcRequestBuilders.post("/personas")
				.contentType("application/json")
		
				.content("{\"nombre\":\"VIVIANA\",\"telefono\":\"241-454-78-12\"}"))
		.andExpect(status().isCreated())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("VIVIANA"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("241-454-78-12"));
			
	}
	*/
	
	@Test
	public void testGetPersonaById() throws Exception{
		
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/3"))
		.andExpect(status().isOk())
		.andExpect(MockMvcResultMatchers.jsonPath("$-id").value(3));
	}
	
	/*
	@Test
	public void testModificarPersona() throws Exception{
		
		mockMvc.perform(MockMvcRequestBuilders
				.put("/personas/2")
				.contentType("application/json")
				.content("{\"nombre\":\"VIVIANA\",\"telefono\":\"241-454-78-13\"}"))
		.andExpect(status().isCreated())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("VIVIANA"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("241-454-78-13"));
	}

	
	
	
	@Test
	public void testEliminarPersona() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.delete("/personas/2"))
		.andExpect(status().isOk());
	}
	*/
	
	
}
