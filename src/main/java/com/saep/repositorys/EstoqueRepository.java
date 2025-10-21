package com.saep.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saep.entities.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long>{

}
