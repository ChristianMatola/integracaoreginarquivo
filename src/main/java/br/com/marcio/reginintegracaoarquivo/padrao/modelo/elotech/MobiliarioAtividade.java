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
@Table(name="tribmobiliarioatividade", schema="aise")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@IdClass(MobiliarioAtividadePk.class)
@Getter @Setter @EqualsAndHashCode @ToString
public class MobiliarioAtividade implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1119351167243725488L;

	@Column(name="tipocadastro", nullable=false, columnDefinition="numeric(10,0)")	
	private BigDecimal tipocadastro = new BigDecimal("2");
	
	@Id
	@Column(name="cadastrogeral", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal cadastrogeral;
	
	@Id
	@Column(name="atividade", nullable=false, columnDefinition="numeric(10,0)")
	private BigDecimal atividade;
	
	@Column(name="atividadeprincipal", columnDefinition="character(1)")
	private String     atividadeprincipal;
	
	@Column(name="gerarlancamento", nullable=false, columnDefinition="character(1)")
	private String     gerarlancamento;

	public MobiliarioAtividade() {
	}

	public MobiliarioAtividade(BigDecimal tipocadastro, BigDecimal cadastrogeral, BigDecimal atividade,
			String atividadeprincipal, String gerarlancamento) {
		super();
		this.tipocadastro = tipocadastro;
		this.cadastrogeral = cadastrogeral;
		this.atividade = atividade;
		this.atividadeprincipal = atividadeprincipal;
		this.gerarlancamento = gerarlancamento;
	}
}
