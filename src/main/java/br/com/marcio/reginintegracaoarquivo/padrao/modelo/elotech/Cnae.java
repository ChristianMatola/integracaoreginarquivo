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
@Table(name="cnae", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
public class Cnae 
{
	@Id
	@Column(name="cnae", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal cnae;
	
	@Column(name="naturezaatividade", columnDefinition="numeric(10,0)")
	private BigDecimal naturezaatividade;
	
	@Column(name="descricao", columnDefinition="character varying(250)")
	private String descricao;
	
	@Column(name="iniciovalidade", columnDefinition="date")
	private Date iniciovalidade;
	
	@Column(name="codigo", columnDefinition="character varying(20)")
	private String codigo;
	
	@Column(name="secao", columnDefinition="character varying(10)")
	private String secao;
	
	@Column(name="movsn", columnDefinition="character(1)")
	private String movsn;
	
	@Column(name="situacaomei", columnDefinition="character(1)")
	private String situacaomei;
	
	@Column(name="situacaosna", columnDefinition="character(1)")
	private String situacaosna;
	
	@Column(name="idunico", columnDefinition="numeric(10,0)")
	private BigDecimal idunico;
	
	@Column(name="classificacaoatividade", columnDefinition="numeric(10,0)")
	private BigDecimal classificacaoatividade;
	
	@Column(name="graurisco", columnDefinition="character(1)")
	private String graurisco;
	
	@Column(name="aliquotareducaoiss", columnDefinition="numeric(15,2)")
	private BigDecimal aliquotareducaoiss;
	
	@Column(name="aliquotaalvara", columnDefinition="numeric(15,2)")
	private BigDecimal aliquotaalvara; 
	
	@Column(name="aliquotaiss", columnDefinition="numeric(15,2)")
	private BigDecimal aliquotaiss;
	
	@Column(name="basecalculo", columnDefinition="character(1)")
	private String basecalculo;
	
	@Column(name="vigilanciasanitaria", columnDefinition="character(1)")
	private String vigilanciasanitaria;
	
	@Column(name="permitealvarasemacessibilidade", columnDefinition="character(1)")
	private String permitealvarasemacessibilidade;
	
	@Column(name="verificararea", columnDefinition="character(1)")
	private String verificararea; 
	
	@Column(name="valorbasecalculo", columnDefinition="numeric(15,2) DEFAULT 0")
	private  BigDecimal valorbasecalculo = new BigDecimal("0");
	
	@Column(name="inativo", columnDefinition="character(1) DEFAULT 'N'::bpchar")
	private  String inativo = "N";
	
	@Column(name="idconfiguracaoatividade", columnDefinition="numeric(19,0)")
	private BigDecimal idconfiguracaoatividade;
	
	@Column(name="permiteservico", columnDefinition="integer,")
	private Integer permiteservico;
	
	@Column(name="vedadamicroempreendedor", columnDefinition="integer,")
	private Integer vedadamicroempreendedor;
	
	@Column(name="vedadasimplesnacional", columnDefinition="integer,")
	private Integer vedadasimplesnacional;
	
	private Cnae() {}


}