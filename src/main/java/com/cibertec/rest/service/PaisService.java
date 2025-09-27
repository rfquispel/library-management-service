package com.cibertec.rest.service;

import java.util.List;
import java.util.Optional;

import com.cibertec.rest.entity.Pais;

public interface PaisService {

	// Operaciones CRUD básicas
	public abstract List<Pais> listaTodos();
	public abstract Pais registra(Pais obj);
	public abstract Pais actualiza(Pais obj);
	public abstract void elimina(int id);
	public abstract Optional<Pais> buscaPorId(int id);
	
	// Operaciones de consulta avanzadas
	public abstract List<Pais> buscaPorNombre(String nombre);
	public abstract Optional<Pais> buscaPorIso(String iso);
	public abstract boolean existePorIso(String iso);
	public abstract boolean existePorNombre(String nombre);

}
