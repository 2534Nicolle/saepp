package com.saep.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saep.entities.Estoque;
import com.saep.repositorys.EstoqueRepository;

@Service
public class EstoqueService {
	
	private final EstoqueRepository estoqueRepository;

	@Autowired
	public EstoqueService(EstoqueRepository estoqueRepository) {
		this.estoqueRepository = estoqueRepository;
	}

	public List<Estoque> getAllEstoques() {
		return estoqueRepository.findAll();
	}

	public Estoque getEstoqueById(Long id) {
		Optional<Estoque> estoque = estoqueRepository.findById(id);
		return estoque.orElse(null);
	}

	public Estoque salvarEstoque(Estoque estoque) {
		return estoqueRepository.save(estoque);
	}

	public Estoque updateEstoque(Long id, Estoque updateEstoque) {
		Optional<Estoque> existingEstoque = estoqueRepository.findById(id);
		if (existingEstoque.isPresent()) {
			updateEstoque.setId(id);
			return estoqueRepository.save(updateEstoque);
		}
		return null;
	}

	public boolean deleteEstoque(Long id) {
		Optional<Estoque> existingEstoque = estoqueRepository.findById(id);
		if (existingEstoque.isPresent()) {
			estoqueRepository.deleteById(id);
			return true;
		}
		return false;
	}
}

