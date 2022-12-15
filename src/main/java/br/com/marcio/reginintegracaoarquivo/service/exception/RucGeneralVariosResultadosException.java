package br.com.marcio.reginintegracaoarquivo.service.exception;

public class RucGeneralVariosResultadosException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public RucGeneralVariosResultadosException(String mensagem) {
		super(mensagem);
	}

	RucGeneralVariosResultadosException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
