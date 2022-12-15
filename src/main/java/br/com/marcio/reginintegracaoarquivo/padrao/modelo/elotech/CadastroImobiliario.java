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
@Table(name="tribcadastroimobiliario", schema="aise")
@Getter @Setter @ToString @EqualsAndHashCode
@IdClass(CadastroImobiliarioPk.class)
public class CadastroImobiliario {
	public CadastroImobiliario() {
		
	}
	
	@Id
	@Column(columnDefinition="numeric(10,0)", nullable=false, insertable =  false, updatable = false)
	private BigDecimal tipocadastro;
	
	@Id
	@Column(columnDefinition="numeric(10,0)", nullable=false, insertable =  false, updatable = false)	
	private BigDecimal cadastrogeral;
	
	@Column(columnDefinition="character varying(30)", nullable=true)
	private String     inscricaocadastral;
	
	@Column(columnDefinition="character varying(50)", nullable=true)
	private String     inscricaocadastralanterior;
	
	@Column(columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal trecho_inscricaocadastral;
	
	@Column(columnDefinition="character varying(20)", nullable=true)
	private String     quadra_inscricaocadastral;
	
	@Column(columnDefinition="character varying(20)", nullable=true)
	private String     lote_inscricaocadastral;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     distrito_inscricaocadastral;
	
	@Column(columnDefinition="character varying(20)", nullable=true)
	private String     setor_inscricaocadastral;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     unidade_inscricaocadastral;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     distrito_descr;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     setor_descr;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     trecho_descr;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     quadra_descr;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     lote_descr;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     unidade_descr;
	
	@Column(columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal imobiliaria;
	
	@Column(columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal condominio;
	
	@Column(columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal loteamento;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal anoaliquotaprogressiva;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal arealote;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal profundidademedia;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal areatotalconstruida;
	
	@Column(columnDefinition="character(1)", nullable=true)
	private String     limitacercamuro;
	
	@Column(columnDefinition="character(1)", nullable=true)
	private String     imovelproprio;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     matricula;
	
	@Column(columnDefinition="character varying(60)", nullable=true)
	private String     cartorio;
	
	@Column
	private Date       datamatricula;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     livro;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     folha;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     facequadra;
	
	@Column(columnDefinition="character(1)", nullable=true)
	private String     caucionado;
	
	@Column(columnDefinition="character varying(60)", nullable=true)
	private String     latitude;
	
	@Column(columnDefinition="character varying(60)", nullable=true)
	private String     longitude;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal areaunidadeconstruida;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal areautillote;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal areaprivativa;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal areacomum;
	
	@Column(columnDefinition="character varying(1000)", nullable=true)
	private String     complementolote;
	
	@Column(columnDefinition="character(1)", nullable=true)
	private String     tipoimovel;
	
	@Column(columnDefinition="numeric(22)", nullable=true)
	private BigDecimal notificacaoaliquotaprogressiva;
	
	@Column(columnDefinition="numeric(10)", nullable=true)
	private BigDecimal grausul;
	
	@Column(columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal minutosul;
	
	@Column(columnDefinition="double precision", nullable=true)
	private BigDecimal segundosul;
	
	@Column(columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal grauoeste;
	
	@Column(columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal minutooeste;
	
	@Column(columnDefinition="double precision", nullable=true)
	private BigDecimal segundooeste;
	
	@Column
	private Date       dataoficioaliquotaprogressiva;
	
	@Column(columnDefinition="character(1)", nullable=true)
	private String     tipolote;
	
	@Column(columnDefinition="character varying(10)", nullable=true)
	private String     quadricula_inscricaocadastral;
	
	@Column(columnDefinition="character varying(20)", nullable=true)
	private String     numeroincra;
	
	@Column(columnDefinition="character(1)", nullable=true)
	private String     situacaodesapropriado;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal idzoneamento;
	
	@Column(columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal ideixo;
	
	@Column(columnDefinition="character varying(15)", nullable=true)
	private String     quadricula_descri;
	
	@Column(columnDefinition="numeric(15,4)", nullable=true)
	private BigDecimal areatotalinscricao;

	@ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumns({
	        @JoinColumn(name="tipocadastro", referencedColumnName="tipocadastro"),
	        @JoinColumn(name="cadastrogeral", referencedColumnName="cadastrogeral")
	    })
    private CadastroGeral cadastroGeralRef;
	
}
