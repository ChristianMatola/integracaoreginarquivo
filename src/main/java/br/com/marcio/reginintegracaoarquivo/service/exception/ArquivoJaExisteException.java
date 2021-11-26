package br.com.marcio.reginintegracaoarquivo.service.exception;

public class ArquivoJaExisteException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public ArquivoJaExisteException(String mensagem) {
		super(mensagem);
	}

	ArquivoJaExisteException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
