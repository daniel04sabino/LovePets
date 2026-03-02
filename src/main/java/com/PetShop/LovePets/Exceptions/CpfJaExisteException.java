package com.PetShop.LovePets.Exceptions;

public class CpfJaExisteException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	public CpfJaExisteException(String msg) {
		super(msg);
	}
}
