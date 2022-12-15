package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="bairro", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
public class Bairro
{
	@Id
	//@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQUENCIALBAIRRO")
	@Column(name="bairro", columnDefinition="double precision", nullable=false)
	private BigDecimal decBairro;

	@Column(name="cidade", columnDefinition="double precision", nullable=false)
	private BigDecimal decCidade;
	
	@Column(name="descricao", length=100)
	private String     strDescricao;

	public Bairro(BigDecimal decBairro, BigDecimal decCidade, String strDescricao) {
		super();
		this.decBairro = decBairro;
		this.decCidade = decCidade;
		this.strDescricao = strDescricao;
	}

	public Bairro() {
		super();
		// TODO Auto-generated constructor stub
	}	
}
