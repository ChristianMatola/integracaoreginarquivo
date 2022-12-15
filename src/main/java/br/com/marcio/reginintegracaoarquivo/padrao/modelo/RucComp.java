package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(schema = "integracaoregin", name = "ruc_comp")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RucComp {
	@Id
	@SequenceGenerator(
			name="RucCompSeq", 
			sequenceName="ruc_comp_id_ruccomp", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "RucCompSeq")
	@Column(name = "id_ruccomp")
	private Integer intIdRucCcomp;

	@Column(name = "id_rucgeneral", nullable = false, unique = false)
	private Integer intIdRucGeneral;

	@Column(name = "rco_rge_pra_protocolo", nullable = false, unique = false, scale = 20)
	private String rcorgepraprotocolo;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "rco_fec_const_nasc", nullable = true)
	private Date rco_fec_const_nasc;

	@Column(name = "rco_num_reg_merc", nullable = true, length = 100)
	private String rco_num_reg_merc;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "rco_fec_reg_merc", nullable = true)
	private Date rco_fec_reg_merc;

	@Column(name = "rco_tge_vtip_doc", nullable = true)
	private Integer rco_tge_vtip_doc;

	@Column(name = "rco_tnc_cod_natur", nullable = true, length = 5)
	private String rco_tnc_cod_natur;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "rco_fec_incorp", nullable = true)
	private Date rco_fec_incorp;

	@Column(name = "rco_val_cap_soc", nullable = true)
	private BigDecimal rco_val_cap_soc;

	@Column(name = "rco_nume", nullable = true, length = 8)
	private String rco_nume;

	@Column(name = "rco_tge_vpais", nullable = true)
	private Integer rco_tge_vpais;

	@Column(name = "rco_tus_cod_usr", nullable = true, length = 15)
	private String rco_tus_cod_usr;

	@Column(name = "rco_ident_comp", nullable = true, length = 200)
	private String rco_ident_comp;

	@Column(name = "rco_ttl_tip_logradoro", nullable = true, length = 30)
	private String rco_ttl_tip_logradoro;

	@Column(name = "rco_direccion", nullable = true, length = 60)
	private String rco_direccion;

	@Column(name = "rco_urbanizacion", nullable = true, length = 60)
	private String rco_urbanizacion;

	@Column(name = "rco_tes_cod_estado", nullable = true, length = 2)
	private String rco_tes_cod_estado;

	@Column(name = "rco_zona_postal", nullable = true, length = 8)
	private String rco_zona_postal;

	@Column(name = "rco_tmu_cod_mun", nullable = true)
	private Integer rco_tmu_cod_mun;

}
