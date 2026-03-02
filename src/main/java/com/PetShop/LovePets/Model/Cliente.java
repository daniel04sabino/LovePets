package com.PetShop.LovePets.Model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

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
	private Long id;
	@Column(name="Nome_Cliente",nullable =false)
	private String nome;
	@Column(name="Email_Cliente",nullable =false)
	private String email;
	@Column(name="CPF_do_cliente", nullable=false)
	private int cpf;
	@Column(name="Número_de_telefone", nullable=false)
	private String telefone;
	@OneToMany(mappedBy = "cliente")
	@JsonManagedReference
    private List<Animal> animais;

	public Cliente() {}
	
	public Cliente(Long id,String nome,String email,int cpf,String telefone) {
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

	public int getCpf() {
		return cpf;
	}

	public void setCpf(int cpf) {
		this.cpf = cpf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	
}