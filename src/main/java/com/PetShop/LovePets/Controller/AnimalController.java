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

import com.PetShop.LovePets.Model.Animal;
import com.PetShop.LovePets.Service.AnimalService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name="Animal",description = "Controle dos animais (CRUD)")
@RestController
@RequestMapping(value="/animal")
public class AnimalController {
	@Autowired
	private AnimalService service;
	@Operation(summary = "Procurar todos animais",description = "Procurar todos os animais cadastrados no banco de dados")
	@GetMapping
	public ResponseEntity<List<Animal>> listarAnimal(){
		return ResponseEntity.status(HttpStatus.OK).body(service.listarAnimal());
	}
	@Operation(summary = "Procurar animal pelo id", description = "Procurar apenas um animal cadastrado")
	@GetMapping(value="/{id}")
	public ResponseEntity<Animal> procurarPorId(@PathVariable Long id){
		return ResponseEntity.status(200).body(service.buscarPorId(id));
	}
	@Operation(summary = "Cadastrar um novo animal",description = "Registrar um animal com todas as suas informações")
	@PostMapping
	public ResponseEntity<String> adicionarAnimal(@RequestBody Animal animal){
		String response = service.adicionarAnimal(animal);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	@Operation(summary = "Editar os dados do animal",description = "Editar dados caso digite o nome errado")
	@PutMapping(value="/{id}")
	public ResponseEntity<String> editarAnimal(@PathVariable Long id,@RequestBody Animal animal) {
		String response = service.editarAnimal(id, animal);
		return ResponseEntity.ok().body(response);
	}
	@Operation(summary = "apagar os dados do animal",description = "apagar dados de um animal.")
	@DeleteMapping(value="/{id}")
	public ResponseEntity<String> deletarAnimal(@PathVariable Long id){
		String response = service.deletarAnimal(id);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
