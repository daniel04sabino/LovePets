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

import com.PetShop.LovePets.Model.Cliente;
import com.PetShop.LovePets.Service.ClienteService;

@RestController
@RequestMapping(value="/cliente")
public class ClienteController {
	@Autowired
	private ClienteService service;
	@GetMapping
	public ResponseEntity<List<Cliente>> listarClientes(){
		return ResponseEntity.status(HttpStatus.OK).body(service.listarClientes());
	}
	@GetMapping(value="/{id}")
	public ResponseEntity<Cliente> procurarPorId(@PathVariable Long id){
		return ResponseEntity.status(200).body(service.buscarPorId(id));
	}
	@PostMapping
	public ResponseEntity<String> adicionarCliente(@RequestBody Cliente cliente){
		String response = service.adicionarCliente(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	@PutMapping(value="/{id}")
	public ResponseEntity<String> editarCliente(@PathVariable Long id,@RequestBody Cliente cliente) {
		String response = service.editarCliente(id, cliente);
		return ResponseEntity.ok().body(response);
	}
	@DeleteMapping
	public ResponseEntity<String> excluirCLiente(@PathVariable Long id){
		String response = service.excluirCliente(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
	}
}
