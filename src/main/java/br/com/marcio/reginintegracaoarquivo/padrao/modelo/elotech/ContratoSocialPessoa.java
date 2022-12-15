package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name="tribcontratosocialpessoa", schema="aise")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@IdClass(ContratoSocialPessoaPk.class)
@Getter @Setter @EqualsAndHashCode @ToString
public class ContratoSocialPessoa implements Serializable
{

	private static final long serialVersionUID = -695131225052660080L;

	@Id
	@Column(name="tipocadastro", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal tipocadastro = new BigDecimal("2");

	@Id
	@Column(name="cadastrogeral", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal cadastrogeral;

	@Id
	@Column(name="pessoa", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal pessoa;

	@Id
	@Column(name="sequencia", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal sequencia;

	@Column(name="percentualcapital", columnDefinition="numeric(15,4)")
	private BigDecimal percentualcapital;

	@Column(name="responsavel", columnDefinition="character(1)")
	private String responsavel;

	@Column(name="idsocioiss", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal idsocioiss; 

	@Column(name="tiposocio", columnDefinition="numeric(10,0)")
	private BigDecimal tiposocio;
	
	@Column(name="tribcontratosocial_idkey", columnDefinition="numeric(15,0)")
	private BigDecimal tribcontratosocial_idkey;
	
	public ContratoSocialPessoa() {}

	public ContratoSocialPessoa(
			BigDecimal cadastrogeral, 
			BigDecimal pessoa,
			BigDecimal sequencia, 
			BigDecimal percentualcapital, 
			String responsavel,
			BigDecimal tiposocio, 
			BigDecimal idsocioiss,
			BigDecimal tribcontratosocial_idkey) {
		super();
		this.cadastrogeral = cadastrogeral;
		this.pessoa = pessoa;
		this.sequencia = sequencia;
		this.percentualcapital = percentualcapital;
		this.responsavel = responsavel;
		this.tiposocio = tiposocio;
		this.idsocioiss = idsocioiss;
		this.tribcontratosocial_idkey = tribcontratosocial_idkey;
	}
}
