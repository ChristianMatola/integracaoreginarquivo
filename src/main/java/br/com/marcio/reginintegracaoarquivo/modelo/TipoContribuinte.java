package br.com.marcio.reginintegracaoarquivo.modelo;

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
@Table(name="regin_tipocontribuinte", schema="integracaoregin")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Getter @Setter @EqualsAndHashCode @ToString
public class TipoContribuinte 
{
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@Column(name="id_tipocontribuinte", nullable=false, unique=true, columnDefinition="serial")
	private Integer intTipoContribuinte;
	
	@Column(name="nome_tipocontribuinte", length=100, nullable=false, unique=true)
	private String  strNomeTipoContribuinte;
	
	@Column(name="tipo_pessoa", nullable=true, unique=false)
	private Integer intTipoPessoa;

}
