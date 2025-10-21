package com.saep.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saep.entities.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
