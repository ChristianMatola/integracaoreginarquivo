package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="regin_tipoempresa", schema="integracaoregin")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Getter @Setter @EqualsAndHashCode @ToString
public class TipoEmpresa
{
	@Id
	@SequenceGenerator(
			name="tipoempresaSeq", 
			sequenceName="regin_tipoempresa_id_tipoempresa_seq", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "tipoempresaSeq")
	@Column(name="id_tipoempresa", nullable=false, unique=true, columnDefinition="serial")
	private Integer intTipoEmpresa;
	
	@Column(name="nome_tipoempresa", length=100, nullable=false, unique=true)
	private String  strTipoEmpresa;

	@Column(name="natureza_juridica", nullable=true, unique=false)
	private Integer intCodigoNaturezaJuridica;

}
