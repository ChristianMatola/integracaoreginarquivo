package br.com.marcio.reginintegracaoarquivo.service.exception;

public class RucRelatProfErroImportacaoException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public RucRelatProfErroImportacaoException(String mensagem) {
		super(mensagem);
	}

	RucRelatProfErroImportacaoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
