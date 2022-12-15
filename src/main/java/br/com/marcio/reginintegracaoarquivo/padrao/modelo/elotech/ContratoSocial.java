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
@Table(name="tribcontratosocial", schema="aise")
@IdClass(ContratoSocialPk.class)
@Getter @Setter @EqualsAndHashCode @ToString
public class ContratoSocial 
{
	@Id
	@Column(name="tipocadastro", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal tipocadastro;
	
	@Id
	@Column(name="cadastrogeral", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal cadastrogeral;
	
	@Id
	@Column(name="sequencia", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal sequencia;
	
	@Column(name="contrato_cartorioalteracao", columnDefinition="character varying(100)")
	private String     contrato_cartorioalteracao;
	
	@Column(name="contrato_registroalteracao", columnDefinition="character varying(100)")
	private String     contrato_registroalteracao;
	
	@Column(name="contrato_averbacaoalteracao", columnDefinition="character varying(100)")
	private String     contrato_averbacaoalteracao;
	
	@Column(name="contrato_dataalteracao", columnDefinition="timestamp without time zone")
	private Date       contrato_dataalteracao;
	
	@Column(name="capitalsocial", columnDefinition="numeric(15,2)")
	private BigDecimal capitalsocial;
	
	@Column(name="valorcotas", columnDefinition="numeric(15,2)")
	private BigDecimal valorcotas;
	
	@Column(name="usuario", columnDefinition="character varying(15)")
	private String     usuario = "REGIN";
	
	@Column(name="tiporegistromercantil", columnDefinition="numeric(10,0)")
	private BigDecimal tiporegistromercantil;
	
	@Column(name="numeroalteracao", columnDefinition="numeric(20,0)")
	private BigDecimal numeroalteracao;
	
	@Column(name="numerojuntacomercial", columnDefinition="character varying(12)")
	private String     numerojuntacomercial;
	
	@Column(name="dataregistrojuntacomercial", columnDefinition="date")
	private Date       dataregistrojuntacomercial;
	
	@Column(name="tipocapitalsocial", columnDefinition="numeric(10,0)")
	private BigDecimal tipocapitalsocial;
	
	@Column(name="observacaodescricaoalteracao", columnDefinition="character varying(250)")
	private String     observacaodescricaoalteracao;
	
	@Column(name="tribcadastromobiliario_idkey", columnDefinition="numeric(15,0)")
	private BigDecimal tribcadastromobiliario_idkey;
	
	@Column(name="idkey", columnDefinition="numeric(15,0)")
	private BigDecimal idkey;
	
	
	public ContratoSocial() {}

	public ContratoSocial(BigDecimal cadastrogeral, 
			              BigDecimal sequencia,
			              BigDecimal capitalsocial,
			              BigDecimal tribcadastromobiliario_idkey,
			              BigDecimal idKey) {
		this.tipocadastro = new BigDecimal("2");
		this.cadastrogeral = cadastrogeral;
		this.sequencia = sequencia;
		this.capitalsocial = capitalsocial;
		this.tribcadastromobiliario_idkey = tribcadastromobiliario_idkey;
		this.idkey = idkey;
	}

		
}
