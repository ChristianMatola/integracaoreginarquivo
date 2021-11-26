package br.com.marcio.reginintegracaoarquivo.service.exception;

public class RucGeneralErroImportacaoException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public RucGeneralErroImportacaoException(String mensagem) {
		super(mensagem);
	}

	RucGeneralErroImportacaoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
