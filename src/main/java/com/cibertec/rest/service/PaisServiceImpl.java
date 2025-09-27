package com.cibertec.rest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cibertec.rest.entity.Pais;
import com.cibertec.rest.repository.PaisRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PaisServiceImpl implements PaisService {

	@Autowired
	private PaisRepository paisRepository;

	@Override
	public List<Pais> listaTodos() {
		log.info("PaisServiceImpl --> listaTodos()");
		return paisRepository.findAll();
	}

	@Override
	public Pais registra(Pais obj) {
		log.info("PaisServiceImpl --> registra(): {}", obj);
		return paisRepository.save(obj);
	}

	@Override
	public Pais actualiza(Pais obj) {
		log.info("PaisServiceImpl --> actualiza(): {}", obj);
		return paisRepository.save(obj);
	}

	@Override
	public void elimina(int id) {
		log.info("PaisServiceImpl --> elimina() ID: {}", id);
		paisRepository.deleteById(id);
	}

	@Override
	public Optional<Pais> buscaPorId(int id) {
		log.info("PaisServiceImpl --> buscaPorId(): {}", id);
		return paisRepository.findById(id);
	}

	@Override
	public List<Pais> buscaPorNombre(String nombre) {
		log.info("PaisServiceImpl --> buscaPorNombre(): {}", nombre);
		return paisRepository.findByNombreContainingIgnoreCase(nombre);
	}

	@Override
	public Optional<Pais> buscaPorIso(String iso) {
		log.info("PaisServiceImpl --> buscaPorIso(): {}", iso);
		return paisRepository.findByIso(iso);
	}

	@Override
	public boolean existePorIso(String iso) {
		log.info("PaisServiceImpl --> existePorIso(): {}", iso);
		return paisRepository.existsByIso(iso);
	}

	@Override
	public boolean existePorNombre(String nombre) {
		log.info("PaisServiceImpl --> existePorNombre(): {}", nombre);
		return paisRepository.existsByNombre(nombre);
	}

}