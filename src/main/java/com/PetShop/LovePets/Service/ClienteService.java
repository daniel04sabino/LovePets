package com.PetShop.LovePets.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.PetShop.LovePets.Exceptions.CpfJaExisteException;
import com.PetShop.LovePets.Exceptions.EmailJaExisteException;
import com.PetShop.LovePets.Exceptions.NaoEncontradoException;
import com.PetShop.LovePets.Exceptions.TelefoneJaExisteException;
import com.PetShop.LovePets.Model.Cliente;
import com.PetShop.LovePets.Repository.ClienteRepository;


@Service
public class ClienteService {
	@Autowired
	private ClienteRepository repository;
	public List<Cliente> listarClientes(){
		return repository.findAll();
	}
	public Cliente buscarPorId(Long id) {
		return repository.findById(id)
	.orElseThrow(()-> new NaoEncontradoException("ID inválido! Cliente não encontrado"));
	}
public String adicionarCliente(Cliente cliente) {
		
		if(repository.existsByEmail(cliente.getEmail())) {
			throw new EmailJaExisteException("Já existe outro usuário com o email:" + cliente.getEmail());
		}
		if(repository.existsByCpf(cliente.getCpf())) {
			throw new CpfJaExisteException("Já existe dados desse cliente com esse Cpf: " +cliente.getCpf());
		}
		if(repository.existsByTelefone(cliente.getTelefone())) {
			throw new TelefoneJaExisteException("Já existe esse telefone no sistema"); 
		}
		repository.save(cliente);
		return "Usuário cadastrado com sucesso!";
	}
public String editarCliente(Long id, Cliente cliente) {
	Cliente response = buscarPorId(id);
	if(cliente.getEmail()  != null) {
		if(!cliente.getEmail().equals(response.getEmail()) && repository.existsByEmail(cliente.getEmail())) {
		throw new EmailJaExisteException("Já existe outro usuário com o email:" + cliente.getEmail());
		
	}
		response.setEmail(cliente.getEmail());
	}
	if(cliente.getTelefone() != null ) {
		if(!cliente.getTelefone().equals(response.getTelefone()) && repository.existsByTelefone(cliente.getTelefone())) {
		throw new CpfJaExisteException("Já existe esse telefone no sistema, entre em contato com "+ cliente.getId());
	}
		response.setTelefone(cliente.getTelefone());
	}
	if(cliente.getNome()!=null) {
		response.setNome(cliente.getNome());
	}
	repository.save(response);
	return"Os dados foram alterados com sucesso!";
	}
public String excluirCliente(Long id) {
	Cliente response = buscarPorId(id);
	repository.delete(response);
	return "Os dados do cliente foram excluido com sucesso!";
}

}