package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.io.Serializable;
import java.math.BigDecimal;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Getter @Setter @EqualsAndHashCode @ToString
public class ContratoSocialPessoaPk implements Serializable 
{

	private static long serialVersionUID = -5268074845377005339L;
	private BigDecimal tipocadastro;
	private BigDecimal cadastrogeral;
	private BigDecimal pessoa;
	private BigDecimal sequencia;
		
}
