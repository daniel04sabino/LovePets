package com.PetShop.LovePets.Exceptions;


public class ProdutoCadastradoException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	public ProdutoCadastradoException(String msg) {
		super(msg);
	}
}