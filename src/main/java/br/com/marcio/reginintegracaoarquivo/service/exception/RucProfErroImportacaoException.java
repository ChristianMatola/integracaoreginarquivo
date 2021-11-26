package br.com.marcio.reginintegracaoarquivo.service.exception;

public class RucProfErroImportacaoException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public RucProfErroImportacaoException(String mensagem) {
		super(mensagem);
	}

	RucProfErroImportacaoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
