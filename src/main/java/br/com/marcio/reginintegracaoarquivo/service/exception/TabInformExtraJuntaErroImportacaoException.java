package br.com.marcio.reginintegracaoarquivo.service.exception;

public class TabInformExtraJuntaErroImportacaoException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public TabInformExtraJuntaErroImportacaoException(String mensagem) {
		super(mensagem);
	}

	TabInformExtraJuntaErroImportacaoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
