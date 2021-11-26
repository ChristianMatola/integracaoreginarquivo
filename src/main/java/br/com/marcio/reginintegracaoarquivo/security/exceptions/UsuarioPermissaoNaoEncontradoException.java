package br.com.marcio.reginintegracaoarquivo.security.exceptions;

public class UsuarioPermissaoNaoEncontradoException  extends RuntimeException {

	private static final long serialVersionUID = -3112946782773764789L;

	public UsuarioPermissaoNaoEncontradoException(String mensagem)
	{
		super(mensagem);
	}
	
	public UsuarioPermissaoNaoEncontradoException(String mensagem, Throwable causa)
	{
		super(mensagem, causa);
	}
}