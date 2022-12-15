package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.io.Serializable;
import java.math.BigDecimal;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @EqualsAndHashCode
public class CadastroGeralPk implements Serializable {

	private static final long serialVersionUID = -9075685231447049014L;

	private BigDecimal tipocadastro;

	private BigDecimal cadastrogeral;
}
