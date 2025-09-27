package com.cibertec.rest.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cibertec.rest.entity.Pais;

public interface PaisRepository extends JpaRepository<Pais, Integer>{
	
	// Buscar por nombre (ignora mayúsculas/minúsculas)
	@Query("SELECT p FROM Pais p WHERE UPPER(p.nombre) LIKE UPPER(CONCAT('%', :nombre, '%'))")
	List<Pais> findByNombreContainingIgnoreCase(@Param("nombre") String nombre);
	
	// Buscar por ISO
	Optional<Pais> findByIso(String iso);
	
	// Verificar si existe por ISO (para validaciones)
	boolean existsByIso(String iso);
	
	// Verificar si existe por nombre
	boolean existsByNombre(String nombre);

}
