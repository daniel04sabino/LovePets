package com.PetShop.LovePets.Handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.PetShop.LovePets.Exceptions.CpfJaExisteException;
import com.PetShop.LovePets.Exceptions.EmailJaExisteException;
import com.PetShop.LovePets.Exceptions.NaoEncontradoException;
import com.PetShop.LovePets.Exceptions.ProdutoCadastradoException;
import com.PetShop.LovePets.Exceptions.TelefoneJaExisteException;


@ControllerAdvice
public class ExceptionHandlers {
	  @ResponseStatus(HttpStatus.NOT_FOUND)
	   @ResponseBody
	   @ExceptionHandler(NaoEncontradoException.class)
	   public String usuarioNaoEncontrado(Exception ex) {
	       return ex.getMessage();

}
	   @ResponseStatus(HttpStatus.CONFLICT)
	   @ResponseBody
	   @ExceptionHandler(EmailJaExisteException.class)
	   public String emailJaExiste(EmailJaExisteException ex) {
		   return ex.getMessage();
	   }
	   
	   @ResponseStatus(HttpStatus.NOT_FOUND)
	   @ResponseBody
	   @ExceptionHandler(Exception.class)
	   public String excecaoGeral(Exception ex) {
		   return ex.getMessage();
	   }
	   @ResponseStatus(HttpStatus.CONFLICT)
	   @ResponseBody
	   @ExceptionHandler(CpfJaExisteException.class)
	   public String cpfJaExiste(CpfJaExisteException ex) {
		   return ex.getMessage();
	   }
	   @ResponseStatus(HttpStatus.CONFLICT)
	   @ResponseBody
	   @ExceptionHandler(TelefoneJaExisteException.class)
	   public String telefoneJaExiste(TelefoneJaExisteException ex) {
		   return ex.getMessage();
	   }
	   @ResponseStatus(HttpStatus.CONFLICT)
	   @ResponseBody
	   @ExceptionHandler(ProdutoCadastradoException.class)
	   public String ProdutoJaCadastrado(ProdutoCadastradoException ex) {
		   return ex.getMessage();
	   }
	   
}
