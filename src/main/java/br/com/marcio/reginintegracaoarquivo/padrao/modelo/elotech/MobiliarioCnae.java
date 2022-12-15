package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="tribmobiliariocnae", schema="aise")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@IdClass(MobiliarioCnaePk.class)
@Getter @Setter @EqualsAndHashCode @ToString
public class MobiliarioCnae 
{

	@Column(name="tipocadastro", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal tipocadastro = new BigDecimal("2");
	
	@Id
	@Column(name="cadastrogeral", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal cadastrogeral;
	
	@Id
	@Column(name="cnae", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal cnae;
	
	@Column(name="cnaeprincipal", columnDefinition="character(1)")
	private String cnaeprincipal;
	
	@Column(name="gerarlancamento", columnDefinition="character(1)")
	private String gerarlancamento;
	
	@Column(name="dataterminoatividade", columnDefinition="date")
	private Date dataterminoatividade;
	
	@Column(name="datainicioatividade", columnDefinition="date")
	private Date datainicioatividade;
	
	@Column(name="datainicio", columnDefinition="date")
	private Date datainicio;
	
	@Column(name="datafim", columnDefinition="date")
	private Date datafim;

	public MobiliarioCnae() {}

	public MobiliarioCnae(BigDecimal cadastrogeral, BigDecimal cnae, String cnaeprincipal,
			String gerarlancamento) {
		this.cadastrogeral = cadastrogeral;
		this.cnae = cnae;
		this.cnaeprincipal = cnaeprincipal;
		this.gerarlancamento = gerarlancamento;
	}
	
}
