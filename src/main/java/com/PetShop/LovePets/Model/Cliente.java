package com.PetShop.LovePets.Model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class Cliente {
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(name = "Id do cliente",description = "Indetificador único do cliente",example = "Id do cliente,não precisa digitar")
	private Long id;
	@Column(name="Nome_Cliente",nullable =false)
	@Schema(name="Nome do cliente",example = "João")
	private String nome;
	@Column(name="Email_Cliente",nullable =false)
	@Schema(name="Email do cliente",example = "joão12@gmail.com")
	private String email;
	@Column(name="CPF_do_cliente", nullable=false)
	@Schema(name="Cpf do cliente",description = "Podendo utilizar -  e .",example ="111-222-333.44")
	private String cpf;
	@Column(name="Número_de_telefone", nullable=false)
	@Schema(name="Número de telefone",description = "Número de telefone do cliente *COM O DDD*",example ="(DDD) 99999-9999")
	private String telefone;
	@OneToMany(mappedBy = "cliente")
	@Schema(name="Animais do cliente",description = "Vinculação com o animal",example = "animais do cliente,não precisa digitar")
	@JsonManagedReference
    private List<Animal> animais;

	public Cliente() {}
	
	public Cliente(Long id,String nome,String email,String cpf,String telefone) {
		super();
		this.id=id;
		this.nome=nome;
		this.email=email;
		this.cpf=cpf;
		this.telefone=telefone;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public List<Animal> getAnimais() {
		return animais;
	}

	public void setAnimais(List<Animal> animais) {
		this.animais = animais;
	}
	
}