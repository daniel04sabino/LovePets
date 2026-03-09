package com.PetShop.LovePets.Controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.RestController;

import com.PetShop.LovePets.Model.Produto;
import com.PetShop.LovePets.Service.ProdutoService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping(value="/produto")
public class ProdutoController {
	@Autowired
	private ProdutoService service;
	@Operation(summary="Listar todos os produtos",description = "Listar todos os produtos e seus dados")
	@GetMapping
	public ResponseEntity<List<Produto>> listarProdutos(){
		return ResponseEntity.status(HttpStatus.OK).body(service.listarProdutos());
	}
	@Operation(summary="Listar um produto",description = " Listar apenas um produto")
	@GetMapping(value="/{id}")
	public ResponseEntity<Produto> procurarPorId(@PathVariable Long id){
		return ResponseEntity.status(200).body(service.buscarPorId(id));
	}
	@Operation(summary="Adicionar produto",description = "Adicionar o produto no estoque com os seus dados")
	@PostMapping
	public ResponseEntity<String> adicionarProduto(@RequestBody Produto produto){
		String response = service.adicionarProduto(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	@Operation(summary="Editar produto",description = "Editar dados do produto como a quantidade de estoque")
	@PutMapping(value="/{id}")
	public ResponseEntity<String> editarProduto(@PathVariable Long id,@RequestBody Produto produto) {
		String response = service.editarProduto(id, produto);
		return ResponseEntity.ok().body(response);
	}
	@Operation(summary="deleter produto",description = " apagar todos os dados de um produto")
	@DeleteMapping(value="/{id}")
	public ResponseEntity<String> deletarProduto(@PathVariable Long id){
		String response = service.deletarProduto(id);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
