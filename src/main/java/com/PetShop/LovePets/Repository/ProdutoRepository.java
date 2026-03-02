package com.PetShop.LovePets.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.PetShop.LovePets.Model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

	boolean existsByNome(String nome);
	boolean existsByCodBarras(String CodBarras);
}
