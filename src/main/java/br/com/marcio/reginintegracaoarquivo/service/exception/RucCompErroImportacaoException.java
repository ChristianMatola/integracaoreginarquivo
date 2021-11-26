package br.com.marcio.reginintegracaoarquivo.service.exception;

public class RucCompErroImportacaoException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public RucCompErroImportacaoException(String mensagem) {
		super(mensagem);
	}

	RucCompErroImportacaoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
