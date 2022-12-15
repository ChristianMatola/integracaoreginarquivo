package br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="regin_tipopessoa", schema="integracaoregin")
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Getter @Setter @EqualsAndHashCode @ToString
public class TipoPessoa 
{
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE)
	@Column(name="id_tipopessoa", nullable=false, unique=true, columnDefinition="serial")
	private Integer intIdTipoPessoa;
	
	@Column(name="nome_tipopessoa", length=100, nullable=false, unique=true)
	private String  strNomeTipoPessoa;
	
	@Column(name="classificacao_mobiliario", nullable=true, unique=false)
	private Integer intCodigoClassificacao;

	
}
