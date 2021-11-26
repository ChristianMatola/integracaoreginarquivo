package br.com.marcio.reginintegracaoarquivo.security.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString
public class UsuarioListaDto {

	private Integer intIdUsuario;
	private String  strNomeUsuario;
	private String  strLoginUsuario;
	private String  strEmailUsuario;
	private Boolean bolAtivoUsuario;
	private Integer intAreaUsuario;
	private Integer intTipoAreaUsuario;
	
	public UsuarioListaDto(Integer intIdUsuario, String strNomeUsuario, String strLoginUsuario, String strEmailUsuario,
			Boolean bolAtivoUsuario, 
			Integer intAreaUsuario,
            Integer intTipoAreaUsuario) {
		super();
		this.intIdUsuario = intIdUsuario;
		this.strNomeUsuario = strNomeUsuario;
		this.strLoginUsuario = strLoginUsuario;
		this.strEmailUsuario = strEmailUsuario;
		this.bolAtivoUsuario = bolAtivoUsuario;
		this.intAreaUsuario = intAreaUsuario;
        this.intTipoAreaUsuario = intTipoAreaUsuario;
	}
}
