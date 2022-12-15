package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="cidade", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
public class Cidade 
{
	@Id
	@Column(name="cidade", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal decCidade;
	
	@Column(name="unidadefederacao", columnDefinition="character(2)")
	private String     strUnidadeFederacao; 
	
	@Column(name="descricaoabreviada", columnDefinition="character varying(100)")
	private String     strDescricaoAbreviada;
	
	@Column(name="descricao", columnDefinition="character varying(100)")
	private String     strDescricao; 
	
	@Column(name="codigonacional", columnDefinition="character varying(20)")
	private String     strCodigoNacional;
	
	@Column(name="pais", columnDefinition="numeric(10,0)")
	private BigDecimal decPais;
	
	@Column(name="codigoibge", columnDefinition="numeric(10,0)")
	private BigDecimal decCodigoIbge;
	
	@Column(name="ativa", columnDefinition="character(1)")
	private String     strAtiva = "S";
		
	@Column(name="datacriacao", columnDefinition="timestamp without time zone")	
	private Date       tmeDatacCriacao;
	
	@Column(name="programa", columnDefinition="character varying(100)")
	private String     strPrograma;
	
	@Column(name="usuario", columnDefinition="character varying(15)")
	private String     strUsuario;
	
	@Column(name="idunico", columnDefinition="numeric(10,0)")
	private BigDecimal decIdUnico;

	public Cidade(BigDecimal decCidade, String strUnidadeFederacao, String strDescricaoAbreviada, String strDescricao,
			String strCodigoNacional, BigDecimal decPais, BigDecimal decCodigoIbge, String strAtiva,
			Date tmeDatacCriacao, String strPrograma, String strUsuario, BigDecimal decIdUnico) {
		super();
		this.decCidade = decCidade;
		this.strUnidadeFederacao = strUnidadeFederacao;
		this.strDescricaoAbreviada = strDescricaoAbreviada;
		this.strDescricao = strDescricao;
		this.strCodigoNacional = strCodigoNacional;
		this.decPais = decPais;
		this.decCodigoIbge = decCodigoIbge;
		this.strAtiva = strAtiva;
		this.tmeDatacCriacao = tmeDatacCriacao;
		this.strPrograma = strPrograma;
		this.strUsuario = strUsuario;
		this.decIdUnico = decIdUnico;
	}

	public Cidade() {

	}
	
}
