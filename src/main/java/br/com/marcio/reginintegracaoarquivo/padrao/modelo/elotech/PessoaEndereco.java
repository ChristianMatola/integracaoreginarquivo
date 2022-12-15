package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name="enderecopessoa", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
@IdClass(PessoaEnderecoPk.class)
public class PessoaEndereco 
{
	@Id
	@Column(name="pessoa",length=10, scale=0, columnDefinition="numeric(10,0)", nullable=false)	
	private BigDecimal decPessoa;
	
	@Id
	@Column(name="sequencia",length=10, scale=0, columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal decSequencia;
	

	@Column(name="tipoendereco", length=1, columnDefinition="character")
	private String     strTipoEndereco;
	
	@Column(name="domiciliofiscalestabelecido", length=1, columnDefinition="character")
	private String     strDomicilioFiscalEstabelecido;
	
	@Column(name="logradouro",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decLogradouro;
	
	@Column(name="numero", length=10)
	private String     strNumero;
	
	@Column(name="complemento", length=100)
	private String     strComplemento;
	
	@Column(name="cidade",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decCidade;
	
	@Column(name="bairro",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decBairro;
	
	@Column(name="cep",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decCep;
	
	@Column(name="unidadefederacao", length=1, columnDefinition="character(2)")
	private String     strUnidadeFederacao;
	
	@Column(name="estado", length=1, columnDefinition="character(2)")
	private String     strEstado;
	
	@Column(name="dataalteracao", length=1, columnDefinition="date")
	private Date       dtaDataAlteracao;
	
	@Column(name="pais",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decPais;
	
	@Column(name="tipoenderecoantigo", length=1, columnDefinition="character")
	private String     strTipoEnderecoAntigo;
	
	@Column(name="iniciovalidade", length=1, columnDefinition="date")
	private Date       dtaInicioValidade;
	
	@Column(name="idunico",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decIdUnico;
	/*
	@Column(name="idkey",length=15, scale=0, nullable=false, columnDefinition="numeric(15,0)")
	private BigDecimal decIdKey;
	
	@Column(name="bairro_idkey", length=15, scale=0, columnDefinition="numeric(15,0)")
	private BigDecimal decBairro_idkey;
	
	@Column(name="logradouro_idkey", length=15, scale=0, columnDefinition="numeric(15,0)")
	private BigDecimal decLogradouro_idkey;
	
	@Column(name="unidadefederacao_idkey", length=15, scale=0, columnDefinition="numeric(15,0)")
	private BigDecimal decUnidadefederacao_idkey;
*/
	public PessoaEndereco(BigDecimal decPessoa, BigDecimal decSequencia, String strTipoEndereco,
			String strDomicilioFiscalEstabelecido, BigDecimal decLogradouro, String strNumero, String strComplemento,
			BigDecimal decCidade, BigDecimal decBairro, BigDecimal decCep, String strUnidadeFederacao, String strEstado,
			Date dtaDataAlteracao, BigDecimal decPais, String strTipoEnderecoAntigo, Date dtaInicioValidade,
			BigDecimal decIdUnico, BigDecimal decIdKey, BigDecimal decBairro_idkey, BigDecimal decLogradouro_idkey,
			BigDecimal decUnidadefederacao_idkey) {
		super();
		this.decPessoa = decPessoa;
		this.decSequencia = decSequencia;
		this.strTipoEndereco = strTipoEndereco;
		this.strDomicilioFiscalEstabelecido = strDomicilioFiscalEstabelecido;
		this.decLogradouro = decLogradouro;
		this.strNumero = strNumero;
		this.strComplemento = strComplemento;
		this.decCidade = decCidade;
		this.decBairro = decBairro;
		this.decCep = decCep;
		this.strUnidadeFederacao = strUnidadeFederacao;
		this.strEstado = strEstado;
		this.dtaDataAlteracao = dtaDataAlteracao;
		this.decPais = decPais;
		this.strTipoEnderecoAntigo = strTipoEnderecoAntigo;
		this.dtaInicioValidade = dtaInicioValidade;
		this.decIdUnico = decIdUnico;
		/*this.decIdKey = decIdKey;
		this.decBairro_idkey = decBairro_idkey;
		this.decLogradouro_idkey = decLogradouro_idkey;
		this.decUnidadefederacao_idkey = decUnidadefederacao_idkey;*/
	}

	public PessoaEndereco() {

	}

}
