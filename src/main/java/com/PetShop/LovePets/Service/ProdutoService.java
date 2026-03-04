package com.PetShop.LovePets.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.PetShop.LovePets.Exceptions.CodBarrasJaExisteException;
import com.PetShop.LovePets.Exceptions.NaoEncontradoException;
import com.PetShop.LovePets.Exceptions.ProdutoCadastradoException;
import com.PetShop.LovePets.Model.Produto;
import com.PetShop.LovePets.Repository.ProdutoRepository;

@Service
public class ProdutoService {
	@Autowired
	private ProdutoRepository repository;
	
	public List<Produto> listarProdutos(){
	return repository.findAll();
	}
	public Produto buscarPorId(Long id) {
		return repository.findById(id)
	.orElseThrow(()-> new NaoEncontradoException("ID inválido! Produto não encontrado"));	
	}
	public String adicionarProduto(Produto produto) {
		if(repository.existsByNome(produto.getNome())) {
			throw new ProdutoCadastradoException("Já existe um produto com esse nome "+ produto.getNome());
			
		}
		
		if(repository.existsByCodBarras(produto.getCodBarras())) {
			throw new CodBarrasJaExisteException("Já exite um produto com esse código de barras");
		}
		repository.save(produto);
		return "Produto cadastrado com sucesso!";
	}
	public String editarProduto(Long id,Produto produto) {
		Produto response = buscarPorId(id);
		if(produto.getNome() !=null) {
			if(!produto.getNome().equals(response.getNome()) && repository.existsByNome(produto.getNome())) {
				throw new ProdutoCadastradoException("Já existe esse produto no sistema: " + produto.getNome());
			}
			response.setNome(produto.getNome());
		}
		if(produto.getCodBarras()!=null) {
			if(!produto.getCodBarras().equals(response.getCodBarras()) && repository.existsByCodBarras(produto.getCodBarras())) {
				throw new CodBarrasJaExisteException("Já existe um produto com o Código de barras");
			}
			response.setCodBarras(produto.getCodBarras());
		}
		if(produto.getQntEstoque()!=null) {
			response.setQntEstoque(produto.getQntEstoque());
		}
		if(produto.getValor() !=null) {
			response.setValor(produto.getValor());
		}
		
		repository.save(response);
		return "Os dados do produto foram editados";
	}
	public String deletarProduto(Long id) {
		Produto response = buscarPorId(id);
		repository.delete(response);
		return "Produto deletado com sucesso!";
	}
}
