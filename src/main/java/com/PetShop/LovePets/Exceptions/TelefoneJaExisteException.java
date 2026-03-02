package com.PetShop.LovePets.Exceptions;

public class TelefoneJaExisteException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	
	public TelefoneJaExisteException(String msg) {
		super(msg);
	}
}