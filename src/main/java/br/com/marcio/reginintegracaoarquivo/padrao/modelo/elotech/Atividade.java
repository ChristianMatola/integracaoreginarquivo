package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="tribatividade", schema="aise")
@Getter @Setter @EqualsAndHashCode @ToString
public class Atividade 
{
	 @Id
	 @Column(name="atividade",length=10, scale=0, columnDefinition="numeric(10,0)", nullable=false)
	 private BigDecimal decAtividade;
	 
	 @Column(name="descricao", length=200)
	 private String descricao;
	 
	 @Column(name="cnae", length=10, scale=0, columnDefinition="numeric(10,0)")
	 private BigDecimal cnae;
	 
	 @Column(name="graurisco", length=10, scale=0, columnDefinition="numeric(10,0)")
	 private BigDecimal graurisco;
	 
	 @Column(name="descricaodetalhada", length=2000)
	 private String descricaodetalhada;
	  
	 @Column(name="agilizaobras", length=1)
	 private String agilizaobras;

}
