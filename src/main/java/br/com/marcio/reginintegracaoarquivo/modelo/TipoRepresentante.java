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
@Table(name="regin_tiporepresentante", schema="integracaoregin")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Getter @Setter @EqualsAndHashCode @ToString
public class TipoRepresentante 
{
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@Column(name="id_tiporepresentante", nullable=false, unique=true, columnDefinition="serial")
	private Integer intTipoRepresentante;
	
	@Column(name="nome_tiporepresentante", length=100, nullable=false, unique=true)
	private String  strNomeTipoRepresentante;
	
	@Column(name="tipo_socio", nullable=true, unique=false)
	private Integer intTipoSocio;
	
}
