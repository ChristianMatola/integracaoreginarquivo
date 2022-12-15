package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="tribcadastrogeral", schema="aise")
@Getter @Setter @ToString @EqualsAndHashCode
@IdClass(CadastroGeralPk.class)
public class CadastroGeral 
{
	@Id
	@Column(name="tipocadastro", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal tipocadastro = new BigDecimal("2");
	
	@Id
	@Column(name="cadastrogeral", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal cadastrogeral;

	@Column(name="pessoa", columnDefinition="numeric(10,0)")
	private BigDecimal pessoa;
	
	@Column(name="exclusaologica", columnDefinition="character(1)", nullable=false)
	private String exclusaologica;
	
	@Column(name="logradouro", columnDefinition="numeric(10,0)")
	private BigDecimal logradouro;
	
	@Column(name="numero", columnDefinition="character varying(10)")
	private String numero;
	
	@Column(name="englobado", columnDefinition="character(1)")
	private String englobado;
	
	@Column(name="complemento", columnDefinition="character varying(200)")
	private String complemento;
	
	@Column(name="suspensoemissao", columnDefinition="character(1)")
	private String suspensoemissao;
	
	@Column(name="cidade", columnDefinition="numeric(10,0)")
	private BigDecimal cidade;
	
	@Column(name="bairro", columnDefinition="numeric(10,0)")
	private BigDecimal bairro;
	
	@Column(name="isentoimposto", columnDefinition="character(1)")
	private String isentoimposto;
	
	@Column(name="isentotaxa", columnDefinition="character(1)")
	private String isentotaxa;
	
	@Column(name="imune", columnDefinition="character(1)")
	private String imune;
	
	@Column(name="correspondencialocal", columnDefinition="character(1)")
	private String correspondencialocal;
	
	@Column(name="datainclusao", columnDefinition="timestamp without time zone")
	private Date datainclusao;
	
	@Column(name="dataalteracao", columnDefinition="timestamp without time zone")
	private Date dataalteracao;
	
	@Column(name="debitoautomatico", columnDefinition="character varying(1)")
	private String debitoautomatico;           
	
	@Column(name="identificacao", columnDefinition="character varying(25)")
	private String identificacao;
	
	@Column(name="dataautorizacao", columnDefinition="date")
	private Date dataautorizacao;
	
	@Column(name="banco", columnDefinition="numeric(10,0)")
	private BigDecimal banco;
	
	@Column(name="agencia", columnDefinition="character varying(10)")
	private String agencia;
	
	@Column(name="usuario", columnDefinition="character varying(15)")
	private String usuario;
	
	@Column(name="idvistoria", columnDefinition="numeric(10,0)")
	private BigDecimal idvistoria;
	
	@Column(name="vistoriado", columnDefinition="character(1)")
	private String vistoriado;
	
	@Column(name="cep", columnDefinition="numeric(10,0)")
	private BigDecimal cep;
	
	@Column(name="codigosistemaanterior", columnDefinition="character varying(15)")
	private String codigosistemaanterior;
	
	@Column(name="codigoisencao", columnDefinition="numeric(10,0)")
	private BigDecimal codigoisencao;
	
	@Column(name="pessoacorrespondencia", columnDefinition="numeric(10,0)")
	private BigDecimal pessoacorrespondencia;
	
	@Column(name="anoisencao", columnDefinition="numeric(10,0)")
	private BigDecimal anoisencao;
	
	@Column(name="fimisencao", columnDefinition="numeric(10,0)")
	private BigDecimal fimisencao;
	
	@Column(name="sequenciaendereco", columnDefinition="numeric(10,0)")
	private BigDecimal sequenciaendereco;
	
	@Column(name="exercicioprocessoisencao", columnDefinition="numeric(10,0)")
	private BigDecimal exercicioprocessoisencao;
	
	@Column(name="processoisencao", columnDefinition="numeric(10,0)")
	private BigDecimal processoisencao;
	
	@Column(name="motivoisencao", columnDefinition="character varying(40)")
	private String motivoisencao;
	
	@Column(name="valorreducaoimposto", columnDefinition="numeric(15,2)")
	private BigDecimal valorreducaoimposto;
	
	@Column(name="valorreducaotaxa", columnDefinition="numeric(15,2)")
	private BigDecimal valorreducaotaxa;
	
	@Column(name="motivoexclusaologica", columnDefinition="numeric(10,0)")
	private BigDecimal motivoexclusaologica;
	
	@Column(name="datarestauracaologica", columnDefinition="timestamp without time zone")
	private Date datarestauracaologica;
	
	@Column(name="dataexclusaologica", columnDefinition="timestamp without time zone")
	private Date dataexclusaologica;
	
	@Column(name="tipocadastroanterior", columnDefinition="numeric(10,0)")
	private BigDecimal tipocadastroanterior;
	
	@Column(name="cadastrogeralanterior", columnDefinition="numeric(15,0)")
	private BigDecimal cadastrogeralanterior;
	
	@Column(name="nomeanterior", columnDefinition="character varying(100)")
	private String nomeanterior;
	
	@Column(name="numerogeo", columnDefinition="character varying(10)")
	private String numerogeo;
	
	@Column(name="enderecocorrespondencia", columnDefinition="character varying(100)")
	private String enderecocorrespondencia;
	
	@Column(name="numerocorrespondencia", columnDefinition="character varying(20)")
	private String numerocorrespondencia;
	
	@Column(name="complementocorrespondencia", columnDefinition="character varying(100)")
	private String complementocorrespondencia;
	
	@Column(name="cidadeufcorrespondencia", columnDefinition="character varying(100)")
	private String cidadeufcorrespondencia;
	
	@Column(name="cepcorrespondencia", columnDefinition="character varying(20),")
	private String cepcorrespondencia;
	
	@Column(name="bairrocorrespondencia", columnDefinition="character varying(100)")
	private String bairrocorrespondencia;
	
	@Column(name="idcadastrogeraliss", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal idcadastrogeraliss;
	
	@Column(name="visivelnfse", columnDefinition="character(1)")
	private String visivelnfse = "S";
	
	@Column(name="enderecoentregacarneanual", columnDefinition="character varying(1)")
	private String enderecoentregacarneanual = "N";
	
	@Column(name="ufcorrespondencia", columnDefinition="character(2)")
	private String ufcorrespondencia;

	@Column(name="idkey", columnDefinition="numeric(15)")
	private BigDecimal idkey;
	
	/*@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="pessoa", referencedColumnName="pessoa")
    private Pessoa pessoaRef;
*/
	public CadastroGeral() {
		
	}

	public CadastroGeral(
			BigDecimal cadastrogeral,
            BigDecimal pessoa, 
            String exclusaologica,
            BigDecimal logradouro, 
            String numero, 
            String englobado, 
            String complemento, 
            String suspensoemissao,
            BigDecimal cidade, 
            BigDecimal bairro, 
            String isentoimposto, 
            String isentotaxa, 
            String imune,
  	         String correspondencialocal, 
  	         Date datainclusao, 
  	         Date dataalteracao, 
  	         String usuario, 
  	         BigDecimal cep,
            String enderecoentregacarneanual,
            BigDecimal idcadastrogeraliss,
            BigDecimal sequenciaendereco,
            BigDecimal idkey)

	{
		super();
		this.cadastrogeral = cadastrogeral;
		this.pessoa = pessoa;
		this.exclusaologica = exclusaologica;
		this.logradouro = logradouro;
		this.numero = numero;
		this.englobado = englobado;
		this.complemento = complemento;
		this.suspensoemissao = suspensoemissao;
		this.cidade = cidade;
		this.bairro = bairro;
		this.isentoimposto = isentoimposto;
		this.isentotaxa = isentotaxa;
		this.imune = imune;
		this.correspondencialocal = correspondencialocal;
		this.datainclusao = datainclusao;
		this.dataalteracao = dataalteracao;
		this.usuario = usuario;
		this.cep = cep;
		this.enderecoentregacarneanual = enderecoentregacarneanual;
		this.idcadastrogeraliss = idcadastrogeraliss;
		this.idkey = idkey;
	}
}


