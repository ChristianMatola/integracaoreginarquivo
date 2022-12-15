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
@Table(name="tribdocumento", schema="aise")
@Getter @Setter @ToString @EqualsAndHashCode
@IdClass(DocumentoPk.class)
public class Documento {
	
	@Id
	@Column(name="entidade", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal entidade;
	
	@Id
	@Column(name="exercicio", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal exercicio;
	
	@Id
	@Column(name="tipodocumento", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal tipodocumento;
	
	@Id
	@Column(name="documento", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal documento;
	
	@Column(name="pessoa", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal pessoa;
	
	@Column(name="cabecalho", columnDefinition="bytea", nullable=true)
	private byte[]     cabecalho;
	
	@Column(name="rodape", columnDefinition="bytea", nullable=true)
	private byte[]     rodape;
	
	@Column(name="impresso", columnDefinition="bpchar(1)")
	private String     impresso;
	
	@Column(name="dataemissao", columnDefinition="date", nullable=true)
	private Date       dataemissao;
	
	@Column(name="datavalidade", columnDefinition="date", nullable=true)
	private Date       datavalidade;
	
	@Column(name="codigovalidacao", columnDefinition="character varying(100)")
	private String     codigovalidacao;
	
	@Column(name="usuario", columnDefinition="character varying(250)")
	private String     usuario;
	
	@Column(name="origemimpressao", columnDefinition="bpchar(1)")
	private String     origemimpressao;
	
	@Column(name="datasolicitacao", columnDefinition="date", nullable=true)
	private Date       datasolicitacao;
	
	@Column(name="exercicioprocesso", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal exercicioprocesso;
	
	@Column(name="idprocesso", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal idprocesso;
	
	@Column(name="observacao", columnDefinition="character varying(4000)")
	private String     observacao;
	
	@Column(name="requerente", columnDefinition="character varying(150)")
	private String     requerente;
	
	@Column(name="cpfrequerente", columnDefinition="character varying(20)")
	private String     cpfrequerente;
	
	@Column(name="tipocadastro", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal tipocadastro;
	
	@Column(name="cadastrogeral", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal cadastrogeral;
	
	@Column(name="exercicioprojeto", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal exercicioprojeto;
	
	@Column(name="projeto", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal projeto;
	
	@Column(name="cancelado", columnDefinition="bpchar(1)")
	private String     cancelado;
	
	@Column(name="subtipo", columnDefinition="bpchar(1)")
	private String     subtipo;
	
	@Column(name="areaacrescimo", columnDefinition="numeric(15,2)", nullable=true)
	private BigDecimal areaacrescimo;
	
	@Column(name="historico", columnDefinition="character varying(1000)")
	private String     historico;
	
	@Column(name="sequenciafinalidade", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal sequenciafinalidade;
	
	@Column(name="sequenciaprofissional", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal sequenciaprofissional;
	
	@Column(name="enderecorequerente", columnDefinition="character varying(150)")
	private String     enderecorequerente;
	
	@Column(name="outrafinalidade", columnDefinition="character varying(150)")
	private String     outrafinalidade;
	
	@Column(name="situacaocadastral", columnDefinition="character varying(60)")
	private String     situacaocadastral;
	
	@Column(name="tipopessoarequerente", columnDefinition="bpchar(1)")
	private String     tipopessoarequerente;
	
	@Column(name="web", columnDefinition="bpchar(1)")
	private String     web;
	
	@Column(name="cnpj_cpf", columnDefinition="character varying(20)")
	private String cnpj_cpf;
	
	@Column(name="idsequenciaitbi", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal idsequenciaitbi;
	
	@Column(name="complemento", columnDefinition="character varying(1000)")
	private String     complemento;
	
	@Column(name="origem", columnDefinition="character varying(200)")
	private String     origem;
	
	@Column(name="condominio", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal condominio;
	
	@Column(name="nomecondominio", columnDefinition="character varying(200)")
	private String     nomecondominio;
	
	@Column(name="endereco", columnDefinition="character varying(200)")
	private String     endereco;
	
	@Column(name="atividadeprincipal", columnDefinition="character varying(500)")
	private String     atividadeprincipal;

	@Column(name="dataaberturaempresa", columnDefinition="date")	
	private Date       dataaberturaempresa;
	
	@Column(name="aliquotaiss", columnDefinition="numeric(15,2)", nullable=true)
	private BigDecimal aliquotaiss;
	
	@Column(name="numeroendereco", columnDefinition="character varying(10)")
	private String     numeroendereco;
	
	@Column(name="codigoendereco", columnDefinition="numeric(15,2)", nullable=true)
	private BigDecimal codigoendereco;
	
	@Column(name="numeroprimeiroalvara", columnDefinition="character varying(100)")
	private String     numeroprimeiroalvara;
	
	@Column(name="anoemissaoalvara", columnDefinition="character varying(100)")
	private String     anoemissaoalvara;
	
	@Column(name="naousounacertidaoespecial", columnDefinition="character varying(30)")
	private String     naousounacertidaoespecial;
	
	@Column(name="finalidade", columnDefinition="character varying(200)")
	private String     finalidade;
	
	@Column(name="info_manual", columnDefinition="bpchar(1)")
	private String     info_manual;
	
	@Column(name="usuariocancelamento", columnDefinition="character varying(250)")
	private String     usuariocancelamento;
	
	@Column(name="datacancelamento", columnDefinition="timestamp", nullable=false)
	private Date       datacancelamento;
	
	@Column(name="observacaocancelamento", columnDefinition="character varying(2000)")
	private String     observacaocancelamento;
	
	@Column(name="sequenciaavaliacaoimobiliario", columnDefinition="numeric(10,0)", nullable=true)
	private BigDecimal sequenciaavaliacaoimobiliario;
	
	@Column(name="valorvenalterritorialitbi", columnDefinition="numeric(15,2)", nullable=true)
	private BigDecimal valorvenalterritorialitbi;
	
	@Column(name="valorvenalpredialitbi", columnDefinition="numeric(15,2)", nullable=true)
	private BigDecimal valorvenalpredialitbi;
	
	@Column(name="arealote", columnDefinition="numeric(15,2)", nullable=true)
	private BigDecimal arealote;
	
	@Column(name="areatotalconstruida", columnDefinition="numeric(15,2)", nullable=true)
	private BigDecimal areatotalconstruida;
	
	@Column(name="assinadodigitalmente", columnDefinition="bpchar(1)")
	private String     assinadodigitalmente;
	
	@Column(name="dataassinatura", columnDefinition="date")
	private Date       dataassinatura;
	
	@Column(name="codigoprancha", columnDefinition="character varying(50)")
	private String     codigoprancha;
	
	@Column(name="dataprimeiroalvara", columnDefinition="date")
	private Date       dataprimeiroalvara;
	
	@Column(name="codigopgd", columnDefinition="character varying(50)")
	private String     codigopgd;
	
	@Column(name="situacao", columnDefinition="numeric(2)", nullable=true)
	private BigDecimal situacao;
	
	@Column(name="valorvenalinformado", columnDefinition="numeric(2)", nullable=true)
	private BigDecimal valorvenalinformado;
	
	@Column(name="valorvenalextenso", columnDefinition="character varying(1000)")
	private String     valorvenalextenso;
	
	@Column(name="idkey", columnDefinition="numeric(15)", nullable=false)
	private BigDecimal idkey;
	
	@Column(name="tribcadastrogeral_idkey", columnDefinition="numeric(15)", nullable=false)
	private BigDecimal tribcadastrogeral_idkey;
	
	@Column(name="tribentidadetributacao_idkey", columnDefinition="numeric(15)", nullable=true)
	private BigDecimal tribentidadetributacao_idkey;
	
	@Column(name="tribdocumentofinalidade_idkey", columnDefinition="numeric(15)", nullable=false)
	private BigDecimal tribdocumentofinalidade_idkey;
	
	@Column(name="databaseatualizacao", columnDefinition="date", nullable=false)
	private Date       databaseatualizacao;
	
	@Column(name="databasemassafalida", columnDefinition="date", nullable=false)
	private Date       databasemassafalida;
	
	@Column(name="mensagemavulsa", columnDefinition="character varying(500)")
	private String     mensagemavulsa;

	@Column(name="id_arquivo_unico", columnDefinition="numeric(10)", nullable=false)
	private BigDecimal id_arquivo_unico;
}
