package com.persona.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


// crosssOriginvincula el proyecto backedn (api rest) con el proyecto frontend
@CrossOrigin(origins = "http://localhost:4200/")
@RestController
@RequestMapping({"personas"})
@Tag(name = "Personas", description = "Operaciones relacionadas a gestión de personas")
public class PersonaController {

	@Autowired
	private IPersonaService service;

    
	
	//localhost:7575/personas/listar
	@Operation(summary = "Obtener el listado de Personas", description = "Devuelve todas las filas de la tabla de Personas")
	@GetMapping("listar")
	public List<Persona> listPersonas(){
		List<Persona> personas = (List<Persona>) service.listPersonas();
		return personas;
		
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Persona> getPersonaById(@PathVariable int id){
		Optional<Persona> persona = service.getPersonasById(id);
		if(persona.isPresent()) {
			return ResponseEntity.ok(persona.get());
	
		}else {
			return ResponseEntity.notFound().build();
		}
		
	}
	
	
	@PostMapping
	public ResponseEntity<Persona> agregarPersona(@RequestBody Persona persona){
		persona = service.savePersona(persona);
		return new ResponseEntity<>(persona,HttpStatus.CREATED);
		
	}
	
	//localhost:7575:personas/52
	@PutMapping("/{id}")
	public ResponseEntity<Persona> modificarPersona(@RequestBody Persona persona, @PathVariable int id){
		persona.setId(id);
		persona = service.savePersona(persona);
		return new ResponseEntity<>(persona,HttpStatus.CREATED);
	}
	
	
	//ELIMINAR 
	/*
	 * localhost:7575/personas/52
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable int id) {
		Optional<Persona> persona = service.getPersonasById(id);
		if(persona.isPresent()) {
			//si esxiste la persona, lo elimina
			service.deletePersona(id);
			return ResponseEntity.ok().build();
			
			
		}else {
			//sino existe envia status 404 not found
			return ResponseEntity.notFound().build();
		}
		
		
	}
}
