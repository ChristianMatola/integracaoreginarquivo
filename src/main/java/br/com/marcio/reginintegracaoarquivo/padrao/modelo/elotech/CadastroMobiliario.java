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
@Table(name="tribcadastromobiliario", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
@IdClass(CadastroMobiliarioPk.class)
public class CadastroMobiliario 
{	
	@Id
	@Column(name="tipocadastro", columnDefinition="numeric(10,0)", nullable=false)	
	private BigDecimal tipocadastro = new BigDecimal("2");
	
	@Id
	@Column(name="cadastrogeral", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal cadastrogeral;
	
	@Column(name="pessoaempresa", columnDefinition="numeric(10,0)")
	private BigDecimal pessoaempresa;
	
	@Column(name="registrofederal", columnDefinition="character varying(20)")
	private String registrofederal;
	
	@Column(name="juntacomercial", columnDefinition="character varying(20)")
	private String juntacomercial;
	
	@Column(name="inscricaoestadual", columnDefinition="character varying(1)")
	private String inscricaoestadual;
	
	@Column(name="numeroregistro", columnDefinition="character varying(20)")
	private String numeroregistro;
	
	@Column(name="gerente", columnDefinition="character varying(60)")
	private String gerente;
	
	@Column(name="microempresa", columnDefinition="character(1)")
	private String microempresa = "N";
	
	@Column(name="areautilizada", columnDefinition="numeric(15,4)")
	private BigDecimal areautilizada;
	
	@Column(name="dataabertura", columnDefinition="date")
	private Date dataabertura;
	
	@Column(name="datavalidadealvara", columnDefinition="date")
	private Date datavalidadealvara;
	
	@Column(name="dataencerramento", columnDefinition="date")
	private Date dataencerramento;
	
	@Column(name="dataultimafiscalizacao", columnDefinition="date")
	private Date dataultimafiscalizacao;
	
	@Column(name="pessoamobiliario", columnDefinition="numeric(10,0)")
	private BigDecimal pessoamobiliario;
	
	@Column(name="categoriamobiliario", columnDefinition="numeric(10,0)")
	private BigDecimal categoriamobiliario;
	
	@Column(name="classificacaomobiliario", columnDefinition="numeric(10,0)")
	private BigDecimal classificacaomobiliario;
	
	@Column(name="dataalvara", columnDefinition="date")
	private Date dataalvara;
	
	@Column(name="supersimples", columnDefinition="character varying(1)")
	private String supersimples = "N"; 
	
	@Column(name="supersimplesanexo", columnDefinition="numeric(10,0)")
	private BigDecimal supersimplesanexo;
	
	@Column(name="tipocadastroimobiliario", columnDefinition="numeric(10,0)")
	private BigDecimal tipocadastroimobiliario;
	
	@Column(name="cadastrogeralimobiliario", columnDefinition="numeric(10,0)")
	private BigDecimal cadastrogeralimobiliario;
	
	@Column(name="exercicioalvara", columnDefinition="numeric(10,0)")
	private BigDecimal exercicioalvara;
	
	@Column(name="entidade", columnDefinition="numeric(10,0)")
	private BigDecimal entidade = new BigDecimal("1");
	
	@Column(name="exercprocessoabertura", columnDefinition="numeric(10,0)")
	private BigDecimal exercprocessoabertura;
	
	@Column(name="idprocessoabertura", columnDefinition="numeric(10,0)")
	private BigDecimal idprocessoabertura;
	
	@Column(name="exercprocessoencerramento", columnDefinition="numeric(10,0)")
	private BigDecimal exercprocessoencerramento;
	
	@Column(name="idprocessoencerramento", columnDefinition="numeric(10,0)")
	private BigDecimal idprocessoencerramento;
	
	@Column(name="numeroalvara", columnDefinition="numeric(10,0)")
	private BigDecimal numeroalvara;
	
	@Column(name="qtdefuncionario", columnDefinition="numeric(10,0)")
	private BigDecimal qtdefuncionario;
	
	@Column(name="cmcresponsavel", columnDefinition="numeric(10,0)")
	private BigDecimal cmcresponsavel;
	
	@Column(name="observacaoalvara", columnDefinition="character varying(4000)")
	private String observacaoalvara;
	
	@Column(name="areapublicidade1", columnDefinition="numeric(15,4)")
	private BigDecimal areapublicidade1;
	
	@Column(name="areapublicidade2", columnDefinition="numeric(15,4)")
	private BigDecimal areapublicidade2;
	
	@Column(name="dataauditoriainicio", columnDefinition="date")
	private Date dataauditoriainicio;
	
	@Column(name="dataauditoriafim", columnDefinition="date")
	private Date dataauditoriafim;
	
	@Column(name="datahomologacao", columnDefinition="date")
	private Date datahomologacao;
	
	@Column(name="ramoatividade", columnDefinition="numeric(10,0)")
	private BigDecimal ramoatividade;
	
	@Column(name="areabombeiro", columnDefinition="numeric(15,2)")
	private BigDecimal areabombeiro;
	
	@Column(name="idnotificacaofiscalizacao", columnDefinition="numeric(10,0)")
	private BigDecimal idnotificacaofiscalizacao;
	
	@Column(name="atividadeprincipal", columnDefinition="character varying(3000)")
	private String atividadeprincipal;
	
	@Column(name="telefone", columnDefinition="character varying(20)")
	private String telefone;
	
	@Column(name="dispensanotafiscal", columnDefinition="character(1)")
	private String dispensanotafiscal;
	
	@Column(name="substituicaotributaria", columnDefinition="character(1)")
	private String substituicaotributaria;
	
	@Column(name="laudo", columnDefinition="numeric(10,0)")
	private BigDecimal laudo;
	
	@Column(name="exerciciolaudo", columnDefinition="numeric(10,0)")
	private BigDecimal exerciciolaudo;
	
	@Column(name="idnaturezajuridica", columnDefinition="numeric(10,0)")
	private BigDecimal idnaturezajuridica;
	
	@Column(name="idcadastromobiliarioiss", columnDefinition="numeric(10,0)")
	private BigDecimal idcadastromobiliarioiss;
	
	@Column(name="areapatio", columnDefinition="numeric(15,4)")
	private BigDecimal areapatio;
	
	@Column(name="areaconstruida", columnDefinition="numeric(15,4)")
	private BigDecimal areaconstruida;
	
	@Column(name="setorvistoria", columnDefinition="numeric(10,0)")
	private BigDecimal setorvistoria;
	
	@Column(name="lotacaovistoria", columnDefinition="numeric(10,0)")
	private BigDecimal lotacaovistoria;
	              
	@Column(name="tribcadastrogeral_idkey", columnDefinition="numeric(15,0)")
	private BigDecimal tribcadastrogeral_idkey;
	                   
	@Column(name="graurisco", columnDefinition="character(1)")
	private String graurisco;
	
	@Column(name="datainicioatividades", columnDefinition="date")
	private Date datainicioatividades;
	
	@Column(name="tipoprocessoabertura", columnDefinition="numeric(10,0)")
	private BigDecimal tipoprocessoabertura;
	
	@Column(name="recolhimentoissmunicipio", columnDefinition="bpchar(1)")
	private String recolhimentoissmunicipio;
	
	@Column(name="iniciorecolhimentoissmunicipio", columnDefinition="date")
	private Date iniciorecolhimentoissmunicipio;
	
	
	public CadastroMobiliario() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CadastroMobiliario(BigDecimal tipocadastro,
			                  BigDecimal cadastrogeral, 
			                  String juntacomercial,
			                  Date dataabertura, 
			                  BigDecimal pessoamobiliario, 
			                  BigDecimal categoriamobiliario,
	 		                  BigDecimal classificacaomobiliario, 
	 		                  BigDecimal idnaturezajuridica, 
			                  BigDecimal areaconstruida,
			                  BigDecimal tribcadastrogeral_idkey) 
	{
		this.tipocadastro = tipocadastro;
		this.cadastrogeral = cadastrogeral;
		this.juntacomercial = juntacomercial;
		this.dataabertura = dataabertura;
		this.pessoamobiliario = pessoamobiliario;
		this.categoriamobiliario = categoriamobiliario;
		this.classificacaomobiliario = classificacaomobiliario;
		this.idnaturezajuridica = idnaturezajuridica;
		this.areaconstruida = areaconstruida;
		this.tribcadastrogeral_idkey = tribcadastrogeral_idkey;
	}
	
}
