package com.PetShop.LovePets.Exceptions;

public class CodBarrasJaExisteException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	public CodBarrasJaExisteException(String msg) {
		super(msg);
	}
}
