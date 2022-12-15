package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import java.io.Serializable;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @EqualsAndHashCode
public class FiltroPesquisaGeral implements Serializable
{
	 private Integer intId;
	 private String  strCampo;
	 private String  strCampoNome;
	 private String  strOperador;
	 private String  strOperadorNome;
	 private String  strSelecao; 
	 private String  strSelecaoNome;
	 private String  strReferencia;
	
	public FiltroPesquisaGeral() {	}
}
