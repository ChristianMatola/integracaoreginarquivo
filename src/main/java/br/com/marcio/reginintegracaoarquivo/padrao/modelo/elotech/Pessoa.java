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
@Table(name="pessoa", schema="aise")
@Getter @Setter @ToString @EqualsAndHashCode
public class Pessoa 
{
    @Id
    //@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQUENCIAL")
	@Column(name="pessoa",length=10, scale=0, columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal decPessoa;
	
	@Column(name="tipopessoa", length=1, columnDefinition="character")
	private String     strTipoPessoa;
	
	@Column(name="nome", length=150)
	private String     strNomePessoa;
	
	@Column(name="nomefantasia", length=150)
	private String     strNomeFantasiaPessoa;
	
	@Column(name="cnpj_cpf", length=20)
	private String     strCnpjCpf;
	
	@Column(name="rg", length=20)
	private String     strRg;
	
	@Column(name="orgaoemissor", length=20)
	private String     strOrgaoEmissor;
	
	@Column(name="dataemissao", columnDefinition="date")
	private Date       dtaDataEmissao;

	@Column(name="inscricaoestadual", length=20)
	private String     strInscricaoEstadual;
	
	@Column(name="sequenciaendereco",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decSequenciaEndereco;
	
	@Column(name="sequenciacontato",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decSequenciaContato;
	
	@Column(name="sequenciabanco",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decSequenciaBanco;
	
	@Column(name="contribuinte", length=1, columnDefinition="character")
	private String     strContribuinte;
	
	@Column(name="fornecedor", length=1, columnDefinition="character")
	private String     strFornecedor;
	
	@Column(name="pessoal", length=1, columnDefinition="character")
	private String     strPessoal;
	
	@Column(name="datainclusao", columnDefinition="date")
	private Date       dtaDataInclusao;
	
	@Column(name="observacao", length=1000)
	private String     strObservacao;
	
	@Column(name="usuarioinclusao", length=15)
	private String     strUsuarioInclusao;
	
	@Column(name="estadoemissor", length=2, columnDefinition="character(2)")
	private String     strEstadoEmissor;
	
	@Column(name="microempresa", length=1, columnDefinition="character")
	private String     strMicroEmpresa;
	
	@Column(name="dataalteracao", columnDefinition="date")
	private Date       decDataAlteracao;
	
	@Column(name="estrangeiro", length=1, columnDefinition="character" )
	private String     strEstrangeiro;
	
	@Column(name="autonomo", length=1, columnDefinition="character")
	private String     strAutonomo;
	
	@Column(name="atividadeprincipal", length=1000)
	private String     strAtividadePrincipal;
	
	@Column(name="inscricaoissqn", length=20)
	private String     strInscricaoIssqn;
	
	@Column(name="dataissqn", columnDefinition="date")
	private Date       dtaDataIssqn;
	
	@Column(name="fornecedorsiscop",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decFornecedorSiscop;
	
	@Column(name="pais",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decPais;
	
	@Column(name="codigosistemaanterior", length=18)
	private String     strCodigoSistemaAnterior;
	
	@Column(name="inativo", length=1)
	private String     strInativo ;
	
	@Column(name="sequenciaimagem",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decSequenciaImagem;
	
	@Column(name="activeformorigem", length=60)
	private String     activeformorigem;
	
	@Column(name="datanascimento", columnDefinition="date")
	private Date       dtaDataNascimento;
	
	@Column(name="nit", length=12)
	private String     strNit;
	
	@Column(name="pispasep", length=12)
	private String     strPisPasep;
	
	@Column(name="dataaberturacnpj", columnDefinition="date")
	private Date       dtaDataAberturacnpj;
	
	@Column(name="nire", length=12)
	private String     strNire;
	
	@Column(name="codigotce", length=20)
	private String     strCodigoTce;
	
	@Column(name="idunico",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decIdUnico;
	
	@Column(name="pessoajuridico",length=10, scale=0, columnDefinition="numeric(10,0)")
	private BigDecimal decPessoaJuridico;
	
	@Column(name="estadocivil", length=1, columnDefinition="character")
	private String     strEstadoCivil;
	
	@Column(name="codigoliberacaosgo", length=50)
	private String     strCodigoLiberacaosgo;
	
	@Column(name="origem", length=1, columnDefinition="character")
	private String     strOrigem;
}
