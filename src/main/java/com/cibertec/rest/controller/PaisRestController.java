package com.cibertec.rest.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cibertec.rest.entity.Pais;
import com.cibertec.rest.service.PaisService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/servicio/pais")
public class PaisRestController {

	@Autowired
	private PaisService paisService;

	/**
	 * Lista todos los países
	 * GET /servicio/pais
	 */
	@GetMapping
	public ResponseEntity<List<Pais>> listar() {
		log.info("PaisRestController --> listar()");
		List<Pais> lista = paisService.listaTodos();
		return ResponseEntity.ok(lista);
	}

	/**
	 * Busca un país por ID
	 * GET /servicio/pais/{id}
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Pais> buscarPorId(@PathVariable int id) {
		log.info("PaisRestController --> buscarPorId(): {}", id);
		Optional<Pais> pais = paisService.buscaPorId(id);
		
		if (pais.isPresent()) {
			return ResponseEntity.ok(pais.get());
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	/**
	 * Busca países por nombre (búsqueda parcial)
	 * GET /servicio/pais/buscar?nombre={nombre}
	 */
	@GetMapping("/buscar")
	public ResponseEntity<List<Pais>> buscarPorNombre(@RequestParam String nombre) {
		log.info("PaisRestController --> buscarPorNombre(): {}", nombre);
		List<Pais> lista = paisService.buscaPorNombre(nombre);
		return ResponseEntity.ok(lista);
	}

	/**
	 * Busca un país por código ISO
	 * GET /servicio/pais/iso/{iso}
	 */
	@GetMapping("/iso/{iso}")
	public ResponseEntity<Pais> buscarPorIso(@PathVariable String iso) {
		log.info("PaisRestController --> buscarPorIso(): {}", iso);
		Optional<Pais> pais = paisService.buscaPorIso(iso);
		
		if (pais.isPresent()) {
			return ResponseEntity.ok(pais.get());
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	/**
	 * Registra un nuevo país
	 * POST /servicio/pais
	 */
	@PostMapping
	public ResponseEntity<Pais> registrar(@RequestBody Pais pais) {
		log.info("PaisRestController --> registrar(): {}", pais);
		
		// Validaciones
		if (pais.getNombre() == null || pais.getNombre().trim().isEmpty()) {
			log.error("El nombre del país es obligatorio");
			return ResponseEntity.badRequest().build();
		}
		
		if (pais.getIso() == null || pais.getIso().trim().isEmpty()) {
			log.error("El código ISO del país es obligatorio");
			return ResponseEntity.badRequest().build();
		}

		// Verificar si ya existe un país con el mismo ISO
		if (paisService.existePorIso(pais.getIso())) {
			log.error("Ya existe un país con el código ISO: {}", pais.getIso());
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}

		// Verificar si ya existe un país con el mismo nombre
		if (paisService.existePorNombre(pais.getNombre())) {
			log.error("Ya existe un país con el nombre: {}", pais.getNombre());
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}
		
		Pais paisRegistrado = paisService.registra(pais);
		return ResponseEntity.status(HttpStatus.CREATED).body(paisRegistrado);
	}

	/**
	 * Actualiza un país existente
	 * PUT /servicio/pais/{id}
	 */
	@PutMapping("/{id}")
	public ResponseEntity<Pais> actualizar(@PathVariable int id, @RequestBody Pais pais) {
		log.info("PaisRestController --> actualizar() ID: {}, Pais: {}", id, pais);
		
		// Verificar si el país existe
		Optional<Pais> paisExistente = paisService.buscaPorId(id);
		if (!paisExistente.isPresent()) {
			log.error("No se encontró el país con ID: {}", id);
			return ResponseEntity.notFound().build();
		}

		// Validaciones
		if (pais.getNombre() == null || pais.getNombre().trim().isEmpty()) {
			log.error("El nombre del país es obligatorio");
			return ResponseEntity.badRequest().build();
		}
		
		if (pais.getIso() == null || pais.getIso().trim().isEmpty()) {
			log.error("El código ISO del país es obligatorio");
			return ResponseEntity.badRequest().build();
		}

		// Establecer el ID para la actualización
		pais.setIdPais(id);
		
		Pais paisActualizado = paisService.actualiza(pais);
		return ResponseEntity.ok(paisActualizado);
	}

	/**
	 * Elimina un país por ID
	 * DELETE /servicio/pais/{id}
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable int id) {
		log.info("PaisRestController --> eliminar() ID: {}", id);
		
		// Verificar si el país existe
		Optional<Pais> pais = paisService.buscaPorId(id);
		if (!pais.isPresent()) {
			log.error("No se encontró el país con ID: {}", id);
			return ResponseEntity.notFound().build();
		}
		
		paisService.elimina(id);
		log.info("País eliminado correctamente con ID: {}", id);
		return ResponseEntity.noContent().build();
	}

	/**
	 * Verifica si existe un país con el código ISO dado
	 * GET /servicio/pais/existe/iso/{iso}
	 */
	@GetMapping("/existe/iso/{iso}")
	public ResponseEntity<Boolean> existePorIso(@PathVariable String iso) {
		log.info("PaisRestController --> existePorIso(): {}", iso);
		boolean existe = paisService.existePorIso(iso);
		return ResponseEntity.ok(existe);
	}

	/**
	 * Verifica si existe un país con el nombre dado
	 * GET /servicio/pais/existe/nombre/{nombre}
	 */
	@GetMapping("/existe/nombre/{nombre}")
	public ResponseEntity<Boolean> existePorNombre(@PathVariable String nombre) {
		log.info("PaisRestController --> existePorNombre(): {}", nombre);
		boolean existe = paisService.existePorNombre(nombre);
		return ResponseEntity.ok(existe);
	}
}