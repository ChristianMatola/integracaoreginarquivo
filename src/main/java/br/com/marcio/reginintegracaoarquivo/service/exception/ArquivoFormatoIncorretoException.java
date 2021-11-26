package br.com.marcio.reginintegracaoarquivo.service.exception;

public class ArquivoFormatoIncorretoException extends RuntimeException {

	private static final long serialVersionUID = -7701327345724300428L;

	public ArquivoFormatoIncorretoException(String mensagem) {
		super(mensagem);
	}

	ArquivoFormatoIncorretoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
