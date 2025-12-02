package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.io.Serializable;
import java.math.BigDecimal;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @EqualsAndHashCode
public class ObservacaoCadastroPk implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 5242573738910922272L;

	private BigDecimal tipocadastro;
	
	private BigDecimal cadastrogeral;
	
	private BigDecimal sequencia;
}
