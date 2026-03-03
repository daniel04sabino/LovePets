package com.PetShop.LovePets.Model;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Produto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(name = "Id do cliente",description = "Indetificador único do cliente")
	private Long id;
	@Column(name="Nome_Do_Produto", nullable=false)
	@Schema(name="Nome do produto",example = "Ração de cachorro")
	private String nome;
	@Column(name="Valor_Do_Produto",nullable=false)
	@Schema(name="Valor do produto",description ="Valor do produto decimal, *USE o . (PONTO) *",example = "20.00(apenas o número com PONTO.")
	private BigDecimal valor;
	@Column(name="Quantidade_Em_Estoque",nullable=false)
	@Schema(name="Quantidade no estoque",description = "Quantidade do produtro no estoque",example = "100_unidades")
	private String qntEstoque;
	@Column(name="Código_de_Barras_Do_Produto",nullable=false)
	@Schema(name="Código de barras do produto",example = "789_876543_001_8")
	private String codBarras;
	
	public Produto() {}
	
	public Produto(Long id,String nome,BigDecimal valor,String qntEstoque,String codBarras) {
		this.id=id;
		this.nome=nome;
		this.valor=valor;
		this.qntEstoque=qntEstoque;
		this.codBarras=codBarras;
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
	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public String getQntEstoque() {
		return qntEstoque;
	}

	public void setQntEstoque(String qntEstoque) {
		this.qntEstoque = qntEstoque;
	}

	public String getCodBarras() {
		return codBarras;
	}

	public void setCodBarras(String codBarras) {
		this.codBarras = codBarras;
	}
	
}
