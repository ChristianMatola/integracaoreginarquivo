package br.com.marcio.reginintegracaoarquivo.security.exceptions;

public class UsuarioNaoEncontradoException extends RuntimeException {

	private static final long serialVersionUID = 7475602708880539570L;

	public UsuarioNaoEncontradoException(String mensagem)
	{
		super(mensagem);
	}
	
	public UsuarioNaoEncontradoException(String mensagem, Throwable causa)
	{
		super(mensagem, causa);
	}
}
