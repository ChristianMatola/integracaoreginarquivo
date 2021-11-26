package br.com.marcio.reginintegracaoarquivo.service.exception;

public class RucEstabErroImportacaoException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public RucEstabErroImportacaoException(String mensagem) {
		super(mensagem);
	}

	RucEstabErroImportacaoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
