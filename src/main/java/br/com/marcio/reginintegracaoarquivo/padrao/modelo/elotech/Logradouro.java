package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.math.BigDecimal;
import java.util.Date;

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
@Table(name="logradouro", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
public class Logradouro 
{

	@Id
	//@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQUENCIALLOGR")
	@Column(name="logradouro",length=10, scale=0, columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal decLogradouro;
	
	@Column(name="cidade",length=10, scale=0, columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal decCidade;
	
	
	@Column(name="tipologradouro",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decTipoLogradouro;
	
	@Column(name="descricao", length=100)
	private String     strDescricao;
		
	@Column(name="correto", length=1, columnDefinition="character")
	private String     strCorreto;
	
	@Column(name="localizacao", length=60)
	private String     strLocalizacao;
	
	@Column(name="desclogradouroinicio", length=60)
	private String     strDescLogradouroInicio;
	
	@Column(name="inativo", length=1, columnDefinition="character")
	private String     strInativo;
	
	@Column(name="descricaoanterior", length=100)
	private String     strDescricaoAnterior;
	
	@Column(name="logradouroinicio",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decLogradouroInicio;
	
	@Column(name="datacriacao",length=10, columnDefinition="timestamp without time zone")
	private Date       dtaDatacriacao;
	
	@Column(name="programa", length=100)
	private String     strPrograma;
	
	@Column(name="usuario", length=15)
	private String     usuario;
	
	@Column(name="idunico",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decIdUnico;
	
	@Column(name="origem", length=1, columnDefinition="character")
	private String     strOrigem;

	public Logradouro(BigDecimal decCidade, BigDecimal decLogradouro, BigDecimal decTipoLogradouro, String strDescricao,
			String strCorreto, String strLocalizacao, String strDescLogradouroInicio, String strInativo,
			String strDescricaoAnterior, BigDecimal decLogradouroInicio, Date dtaDatacriacao, String strPrograma,
			String usuario, BigDecimal decIdUnico, String strOrigem) {
		super();
		this.decCidade = decCidade;
		this.decLogradouro = decLogradouro;
		this.decTipoLogradouro = decTipoLogradouro;
		this.strDescricao = strDescricao;
		this.strCorreto = strCorreto;
		this.strLocalizacao = strLocalizacao;
		this.strDescLogradouroInicio = strDescLogradouroInicio;
		this.strInativo = strInativo;
		this.strDescricaoAnterior = strDescricaoAnterior;
		this.decLogradouroInicio = decLogradouroInicio;
		this.dtaDatacriacao = dtaDatacriacao;
		this.strPrograma = strPrograma;
		this.usuario = usuario;
		this.decIdUnico = decIdUnico;
		this.strOrigem = strOrigem;
	}

	public Logradouro() {

	}

}
