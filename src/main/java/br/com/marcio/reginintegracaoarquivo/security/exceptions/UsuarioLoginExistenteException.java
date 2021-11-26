package br.com.marcio.reginintegracaoarquivo.security.exceptions;

public class UsuarioLoginExistenteException extends RuntimeException {

	private static final long serialVersionUID = -7339707438698933212L;

	public UsuarioLoginExistenteException(String mensagem)
	{
		super(mensagem);
	}
	
	public UsuarioLoginExistenteException(String mensagem, Throwable causa)
	{
		super(mensagem, causa);
	}
}
