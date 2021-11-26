package br.com.marcio.reginintegracaoarquivo.modelo.dto;

import java.util.List;

import br.com.marcio.reginintegracaoarquivo.modelo.FiltroPesquisaGeral;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
 
@Getter @Setter
@ToString @EqualsAndHashCode
public class PesquisaGeralDto {
	private List<FiltroPesquisaGeral> lstFiltroPesquisaGeral;
	private String strUsuario;
}
