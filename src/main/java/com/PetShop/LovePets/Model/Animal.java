package com.PetShop.LovePets.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Animal {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@JoinColumn(name="Nome_do_animal",nullable= false)
	private String nome;
	@JoinColumn(name="Idade_do_animal",nullable= false)
	private Integer idade;
	@JoinColumn(name="Raça_do_animal",nullable= false)
	private String raca;
	@JoinColumn(name="Cor_do_animal",nullable= false)
    private String cor;
	@JoinColumn(name="Sexo_do_animal",nullable= false)
    @Enumerated(EnumType.STRING)
    private Sexo sexo;
	@ManyToOne
	@JoinColumn(name="cliente_id")
	@JsonBackReference
	private Cliente cliente;
	
	public Animal() {}
	
	public Animal(Long id,String nome,Integer idade,String raca,String cor,Sexo sexo) {
		super();
		this.id=id;
		this.nome=nome;
		this.idade=idade;
		this.raca=raca;
		this.cor=cor;
		this.sexo=sexo;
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

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public String getRaca() {
		return raca;
	}

	public void setRaca(String raca) {
		this.raca = raca;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public Sexo getSexo() {
		return sexo;
	}

	public void setSexo(Sexo sexo) {
		this.sexo = sexo;
	}
	
}
