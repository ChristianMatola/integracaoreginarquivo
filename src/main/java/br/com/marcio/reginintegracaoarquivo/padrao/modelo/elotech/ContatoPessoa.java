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
@Table(name="contatopessoa", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
public class ContatoPessoa 
{
	@Id
	@Column(columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal pessoa;
	
	@Column(columnDefinition="numeric(10,0)", nullable=false)
	private BigDecimal sequencia;
		
	@Column(columnDefinition="character varying(10)")
	private String nome;
	
	@Column(columnDefinition="character varying(20)")
	private String telefoneresidencial;
	
	@Column(columnDefinition="character varying(20)")
	private String telefonecomercial;
	
	@Column(columnDefinition="character varying(20)")
	private String telefonefax;
	
	@Column(columnDefinition="character varying(20)")
	private String telefonecelular;
	
	@Column(columnDefinition="character varying(1,0)")
	private String email;
	
	@Column(columnDefinition="character varying(100)")
	private String homepage;
	
	@Column(columnDefinition="character(1)")
	private String representantelegal;
	
	@Column(columnDefinition="date")
	private Date   iniciovalidade;
	
	@Column(columnDefinition="numeric(22,0)")
	private BigDecimal idunico;
	
	@Column(columnDefinition="date")
	private Date datainclusao;
	
	@Column(columnDefinition="date")
	private Date dataalteracao;
	
	@Column(columnDefinition="numeric(15,0)")
	private BigDecimal idkey;
	
}
