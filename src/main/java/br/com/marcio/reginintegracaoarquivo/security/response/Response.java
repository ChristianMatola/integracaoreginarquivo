package br.com.marcio.reginintegracaoarquivo.security.response;

import java.util.ArrayList;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Response<T> {

	private T data;
	private ArrayList<String> errors;
    private Long status;
    private String titulo;
    private String mensagem;
    private long timesatamp;
    
	public Response() {
	}
}
