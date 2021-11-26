package br.com.marcio.reginintegracaoarquivo.security.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RequestPass {
	private String usuario;
	private String email;
	private String senha;
	private String senhanova;
}
