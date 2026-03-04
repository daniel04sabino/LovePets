package com.PetShop.LovePets.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.PetShop.LovePets.Exceptions.NaoEncontradoException;
import com.PetShop.LovePets.Model.Animal;
import com.PetShop.LovePets.Repository.AnimalRepository;


@Service
public class AnimalService {
	@Autowired
	private AnimalRepository repository;

	
	public List<Animal> listarAnimal(){
		return repository.findAll();
	}
	public Animal buscarPorId(Long id) {
		return repository.findById(id)
	.orElseThrow(()-> new NaoEncontradoException("ID inválido! Informou um ID inexistente"));
	}
	public String adicionarAnimal(Animal animal) {
		repository.save(animal);
		return "Animal cadastrado com sucesso!";
	}
	public String editarAnimal(Long id,Animal animal) {
		Animal response = buscarPorId(id);
		if(animal.getNome() != null) {
			response.setNome(animal.getNome());
		}
		if(animal.getPet()!=null) {
			response.setPet(animal.getPet());
		}
		if(animal.getCor() !=null) {
			response.setCor(animal.getCor());
		}
		if(animal.getRaca()!=null) {
			response.setRaca(animal.getRaca());
		}
		if(animal.getSexo() !=null) {
			response.setSexo(animal.getSexo());
		}
		if(animal.getCliente() !=null) {
			response.setCliente(animal.getCliente());
		}
		repository.save(response);
		return "Os dados do animal foram editados com sucesso!";
	}
	
	public String deletarAnimal(long id) {
		Animal response = buscarPorId(id);
		repository.delete(response);
		return "Os dados do animal foram deletado com sucesso!";
	}
}
