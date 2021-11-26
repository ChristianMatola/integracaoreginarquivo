package br.com.marcio.reginintegracaoarquivo.service.exception;

public class RucActvEconErroImportacaoException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public RucActvEconErroImportacaoException(String mensagem) {
		super(mensagem);
	}

	RucActvEconErroImportacaoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
