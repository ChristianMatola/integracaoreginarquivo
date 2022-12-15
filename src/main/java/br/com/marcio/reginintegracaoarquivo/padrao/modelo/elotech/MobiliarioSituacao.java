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
@Table(name="tribmobiliariosituacao", schema="aise")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@IdClass(MobiliarioSituacaoPk.class)
@Getter @Setter @EqualsAndHashCode @ToString
public class MobiliarioSituacao 
{
	public MobiliarioSituacao(BigDecimal cadastrogeral, BigDecimal sequencia, String atual,
			BigDecimal situacaomobiliario, Date datainclusao, String usuarioinclusao, BigDecimal entidade) {
		this.cadastrogeral = cadastrogeral;
		this.sequencia = sequencia;
		this.atual = atual;
		this.situacaomobiliario = situacaomobiliario;
		this.datainclusao = datainclusao;
		this.usuarioinclusao = usuarioinclusao;
		this.entidade = entidade;
	}
	public MobiliarioSituacao(BigDecimal cadastrogeral, BigDecimal sequencia, String atual,
			BigDecimal situacaomobiliario, Date datainclusao, String usuarioinclusao, BigDecimal entidade,
			String observacao) {
		this.cadastrogeral = cadastrogeral;
		this.sequencia = sequencia;
		this.atual = atual;
		this.situacaomobiliario = situacaomobiliario;
		this.datainclusao = datainclusao;
		this.usuarioinclusao = usuarioinclusao;
		this.entidade = entidade;
		this.observacao = observacao;
	}
	public MobiliarioSituacao() {}

	@Column(name="tipocadastro", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal tipocadastro = new BigDecimal("2");
	
	@Id
	@Column(name="cadastrogeral", nullable=false, unique=true, columnDefinition="numeric(10,0)")
	private BigDecimal cadastrogeral;
	
	@Column(name="sequencia", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal sequencia;
	
	@Column(name="atual", nullable=false, columnDefinition="character(1)")
	private String     atual;
	
	@Column(name="situacaomobiliario", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal situacaomobiliario;
	
	@Column(name="motivo", columnDefinition="character(1)")
	private String     motivo;
	
	@Column(name="observacao", columnDefinition="character varying(1000)")
	private String     observacao;
	
	@Column(name="dataalteracao", columnDefinition="timestamp without time zone")
	private Date       dataalteracao;
	
	@Column(name="datainclusao", columnDefinition="timestamp without time zone")
	private Date       datainclusao;
	
	@Column(name="usuarioinclusao", columnDefinition="character varying(15)")
	private String     usuarioinclusao;
	
	@Column(name="entidade", columnDefinition="numeric(10,0)")
	private BigDecimal entidade = new BigDecimal("1");
	
	@Column(name="exercicioprocesso", columnDefinition="numeric(10,0)")
	private BigDecimal exercicioprocesso;
	
	@Column(name="idprocesso", columnDefinition="numeric(10,0)")
	private BigDecimal idprocesso;
	
	@Column(name="dataencerramento", columnDefinition="date")
	private Date       dataencerramento;

}
