package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.io.Serializable;
import java.math.BigDecimal;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Getter @Setter @EqualsAndHashCode @ToString
public class MobiliarioCnaePk implements Serializable {

	private static final long serialVersionUID = 1L;

	private BigDecimal cadastrogeral;
	private BigDecimal cnae;
	
}
