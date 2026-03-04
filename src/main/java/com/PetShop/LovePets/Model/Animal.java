package com.PetShop.LovePets.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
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
	@Schema(name = "Id do animal",description = "Indetificador único do animal",example = "Não digite o id")
	private Long id;
	@Column(name="Nome_do_animal",nullable= false)
	@Schema(description = "nome do animal", example = "Rex")
	private String nome;
	@Column(name="Idade_do_animal",nullable= false)
	@Schema(name="Idade do animal",example = "1 ano, 2 anos")
	private String idade;
	@Column(name="Qual_animal",nullable=false)
	@Schema(name="Animal",example = "Cachorro,Gato e Coelho")
	private String pet;
	@Column(name="Raça_do_animal",nullable= false)
	@Schema(name="Raça do animal",example = "Chihuahua,Pitbull e Pasto alemão")
	private String raca;
	@Column(name="Cor_do_animal",nullable= false)
	@Schema(name="Cor do animal",example = "Branco,preto,marrom ... ")
    private String cor;
	@Column(name="Sexo_do_animal",nullable= false)
	@Schema(name="sexo do animal", example = "MACHO ou FEMEA")
    @Enumerated(EnumType.STRING)
    private Sexo sexo;
	@ManyToOne
	@JoinColumn(name="cliente_id")
	@JsonBackReference
	@Schema(name="Id do cliente",description="Vinculação do cachorro com o cliente(Dono)",example = "id,1(do cliente)")
	private Cliente cliente;
	
	public Animal() {}
	
	public Animal(Long id,String nome,String idade,String pet,String raca,String cor,Sexo sexo) {
		super();
		this.id=id;
		this.nome=nome;
		this.idade=idade;
		this.pet=pet;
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

	public String getIdade() {
		return idade;
	}

	public void setIdade(String idade) {
		this.idade = idade;
	}

	public String getPet() {
		return pet;
	}

	public void setPet(String pet) {
		this.pet = pet;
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

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
}
