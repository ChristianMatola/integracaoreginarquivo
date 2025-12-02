package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="tribobservacao", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
@RequiredArgsConstructor
@IdClass(ObservacaoCadastroPk.class)
public class ObservacaoCadastro 
{	
	@Id
	@Column(name="tipocadastro", columnDefinition="numeric(10,0)", nullable=false)	
	private BigDecimal tipocadastro = new BigDecimal("2");
	
	@Id
	@Column(name="cadastrogeral", columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal cadastrogeral;
	
	@Id
	@Column(name="sequencia", columnDefinition="numeric(10,0)")
	private BigDecimal sequencia;
	
	@Column(name="descricao", columnDefinition="character varying(4000)")
	private String descricao;
	
	@Column(name="data", columnDefinition="date")
	private Date data;
	
	@Column(name="usuario", columnDefinition="character varying(1)")
	private String usuario;
	
	@Column(name="restritiva", columnDefinition="character varying(1)")
	private String restritiva;

	
	
}
