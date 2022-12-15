package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Id;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @EqualsAndHashCode
public class DocumentoPk implements Serializable {	
	
	private static final long serialVersionUID = -7048456939416397665L;
	private BigDecimal entidade;
	private BigDecimal exercicio;
	private BigDecimal tipodocumento;
	private BigDecimal documento;
	
}
