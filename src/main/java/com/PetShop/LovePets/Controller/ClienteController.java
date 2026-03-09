package com.PetShop.LovePets.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.PetShop.LovePets.Model.Cliente;
import com.PetShop.LovePets.Service.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name="Cliente(dono)", description ="Controle dos clientes(CRUD)")
@CrossOrigin(origins = "*")
@RestController
@RequestMapping(value="/cliente")
public class ClienteController {
	@Autowired
	private ClienteService service;
	@Operation(summary ="Listar todos os clientes")
	@GetMapping
	public ResponseEntity<List<Cliente>> listarClientes(){
		return ResponseEntity.status(HttpStatus.OK).body(service.listarClientes());
	}
	@Operation(summary="Listar cliente por id",description = "Buscar dados de apenas 1 cliente")
	@GetMapping(value="/{id}")
	public ResponseEntity<Cliente> procurarPorId(@PathVariable Long id){
		return ResponseEntity.status(200).body(service.buscarPorId(id));
	}
	@Operation(summary="adicionar cliente",description = "Adicionar dados de um novo cliente")
	@PostMapping
	public ResponseEntity<String> adicionarCliente(@RequestBody Cliente cliente){
		String response = service.adicionarCliente(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	@Operation(summary="Editar cliente", description = "Editar dados do cliente")
	@PutMapping(value="/{id}")
	public ResponseEntity<String> editarCliente(@PathVariable Long id,@RequestBody Cliente cliente) {
		String response = service.editarCliente(id, cliente);
		return ResponseEntity.ok().body(response);
	}
	@Operation(summary="Excluir cliente",description = "apagar dados do clientes")
	@DeleteMapping(value="/{id}")
	public ResponseEntity<String> excluirCLiente(@PathVariable Long id){
		String response = service.excluirCliente(id);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
