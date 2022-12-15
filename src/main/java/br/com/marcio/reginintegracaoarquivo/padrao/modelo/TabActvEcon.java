package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(schema = "integracaoregin", name = "tab_actv_econ")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TabActvEcon {
	@Id
	@SequenceGenerator(
			name="tabActvEconSeq", 
			sequenceName="tab_actv_econ_seq", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "tabActvEconSeq")
	@Column(name = "id_tabactvecon", nullable = false)
	private Integer intIdTabActvEcon;

	@Column(name = "id_rucgeneral", nullable = false)
	private Integer intIdRucGeneral;

	@Column(name = "tae_cod_actvd", nullable = false, scale = 7)
	private String tae_cod_actvd;

	@Column(name = "tae_desc", nullable = false, scale = 250)
	private String tae_desc;

	@Column(name = "tae_taf_form_ativ", nullable = false, scale = 5)
	private String tae_taf_form_ativ;

	@Column(name = "tae_status", nullable = false)
	private Integer tae_status;

	@Column(name = "tae_desc_adicional", nullable = false)
	private Integer tae_desc_adicional;

	@Column(name = "tae_versao", nullable = false, scale = 3)
	private String tae_versao;

	@Column(name = "tae_flag_mei", nullable = false)
	private Integer tae_flag_mei;

	@ManyToOne
	@JoinColumn(name = "id_rucgeneral", nullable = true, insertable = false, updatable = false)
	private RucGeneral rucGeneral;
}
