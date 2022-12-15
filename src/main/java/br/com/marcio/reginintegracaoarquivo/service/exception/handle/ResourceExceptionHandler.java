package br.com.marcio.reginintegracaoarquivo.service.exception.handle;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import br.com.marcio.reginintegracaoarquivo.security.exceptions.UsuarioLoginExistenteException;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import br.com.marcio.reginintegracaoarquivo.service.exception.ArquivoFormatoIncorretoException;
import br.com.marcio.reginintegracaoarquivo.service.exception.ArquivoJaExisteException;
import br.com.marcio.reginintegracaoarquivo.service.exception.RucCompErroImportacaoException;
import br.com.marcio.reginintegracaoarquivo.service.exception.RucEstabErroImportacaoException;
import br.com.marcio.reginintegracaoarquivo.service.exception.RucGeneralErroImportacaoException;
import br.com.marcio.reginintegracaoarquivo.service.exception.RucGeneralVariosResultadosException;
import br.com.marcio.reginintegracaoarquivo.service.exception.RucProfErroImportacaoException;
import br.com.marcio.reginintegracaoarquivo.service.exception.RucRelatProfErroImportacaoException;
import br.com.marcio.reginintegracaoarquivo.service.exception.TabActvEconErroImportacaoException;

@ControllerAdvice
public class ResourceExceptionHandler {
	                  
	@ExceptionHandler(ArquivoJaExisteException.class)
	public ResponseEntity<Response> handlerArquivoJaExisteException(ArquivoJaExisteException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(409l);
		response.setTitulo("Arquivo importado já existe.");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	
	@ExceptionHandler(ArquivoFormatoIncorretoException.class)
	public ResponseEntity<Response> handlerArquivoFormatoIncorretoException(ArquivoFormatoIncorretoException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(412l);
		response.setTitulo("Arquivo com formato incorreto.");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.PRECONDITION_FAILED).body(response);
	}
	
	@ExceptionHandler(RucGeneralErroImportacaoException.class)
	public ResponseEntity<Response> handlerRucGeneralErroImportacao(RucGeneralErroImportacaoException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(409l);
		response.setTitulo("Erro na gravação dos dados(RUCGENERAL)");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	
	@ExceptionHandler(RucRelatProfErroImportacaoException.class)
	public ResponseEntity<Response> handlerRucRelatProfErroImportacao(RucRelatProfErroImportacaoException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(409l);
		response.setTitulo("Erro na gravação dos dados (RUCRELATPROF)");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	@ExceptionHandler(RucProfErroImportacaoException.class)
	public ResponseEntity<Response> handlerRucProfErroImportacao(RucProfErroImportacaoException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(409l);
		response.setTitulo("Erro na gravação dos dados (RUCRELATPROF)");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	@ExceptionHandler(RucCompErroImportacaoException.class)
	public ResponseEntity<Response> handlerRucCompErroImportacao(RucCompErroImportacaoException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(409l);
		response.setTitulo("Erro na gravação dos dados (RUCCOMP)");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	@ExceptionHandler(RucEstabErroImportacaoException.class)
	public ResponseEntity<Response> handlerRucEstabErroImportacao(RucEstabErroImportacaoException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(409l);
		response.setTitulo("Erro na gravação dos dados (RUCESTAB)");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	@ExceptionHandler(TabActvEconErroImportacaoException.class)
	public ResponseEntity<Response> handlerTabEstabErroImportacao(TabActvEconErroImportacaoException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(409l);
		response.setTitulo("Erro na gravação dos dados (RUCESTAB)");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	
	@ExceptionHandler(UsuarioLoginExistenteException.class)
	public ResponseEntity<Response> handlerUsuarioLoginExistenteException(UsuarioLoginExistenteException e, HttpServletRequest r){
		
		Response response  = new Response();
		response. setStatus(409l);
		response.setTitulo("Login informado já existe, verifique!");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	
	@ExceptionHandler(RucGeneralVariosResultadosException.class)
	public ResponseEntity<Response> handlerRucGeneralVariosResultadosException(RucGeneralVariosResultadosException e, HttpServletRequest r){
		
		Response response  = new Response();
		response.setStatus(409l);
		response.setTitulo("Existem várias empresas com o mesmo CNPJ/CPF com situação ativa, verifique!");
		response.setMensagem(e.getMessage());
		response.setTimesatamp(System.currentTimeMillis());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
}


