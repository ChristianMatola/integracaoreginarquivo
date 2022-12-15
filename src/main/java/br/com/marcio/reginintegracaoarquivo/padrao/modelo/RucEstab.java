package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import java.math.BigDecimal;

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
@Table(schema = "integracaoregin", name = "ruc_estab")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RucEstab {
	@Id
	@Column(name="id_rucestab", nullable=false, unique=true)
	@SequenceGenerator(
			name="RucEstabSeq", 
			sequenceName="ruc_estab_id_rucestab", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "RucEstabSeq")
	private Integer intIdRucEstab;

	@Column(name="id_rucgeneral", nullable=false, unique=false)
	private Integer intIdRucGeneral;
	
	@Column(name="RES_RGE_PRA_PROTOCOLO", nullable=false, unique=true, scale=20)
	private String  resRgePraProtocolo;
	
	@Column(name="res_ide_estab", nullable=true, unique=false)
	private Integer res_ide_estab;
	
	@Column(name="res_tip_estab", nullable=true, unique=false)
	private Integer res_tip_estab;
	
	@Column(name="res_tge_ttip_reg", nullable=true, unique=false)
	private Integer res_tge_ttip_reg;
	
	@Column(name="res_tge_vtip_reg", nullable=true, unique=false)
	private Integer res_tge_vtip_reg;
	
	@Column(name="res_tge_tcond_uso", nullable=true, unique=false)
	private Integer res_tge_tcond_uso;
	
	@Column(name="res_tge_vcond_uso", nullable=true, unique=false)
	private Integer res_tge_vcond_uso;
	
	@Column(name="res_area", nullable=true, unique=false)
	private BigDecimal res_area;
	
	@Column(name="res_tge_tuni_medid", nullable=true, unique=false)
	private Integer res_tge_tuni_medid;
	
	@Column(name="res_tge_vuni_medid", nullable=true, unique=false)
	private Integer res_tge_vuni_medid;
	
	@Column(name="res_nume", nullable=true, unique=false)
	private String res_nume;
	
	@Column(name="res_tus_cod_usr", nullable=false, unique=false, scale=15)
	private String res_tus_cod_usr;
	
	@Column(name="res_nom_estab", nullable=false, unique=false, scale=300)
	private String res_nom_estab;
	
	@Column(name="res_ident_comp", nullable=false, unique=false, scale=200)
	private String res_ident_comp;
	
	@Column(name="res_ttl_tip_logradouro", nullable=false, unique=false, scale=30)
	private String res_ttl_tip_logradouro;
	
	@Column(name="res_direccion", nullable=false, unique=false, scale=60)
	private String res_direccion;
	
	@Column(name="res_urbanizacion", nullable=false, unique=false, scale=60)
	private String res_urbanizacion;
	
	@Column(name="res_tes_cid_estado", nullable=false, unique=false, scale=60)
	private String res_tes_cid_estado;
	
	@Column(name="res_zona_postal", nullable=false, unique=false, scale=8)
	private String res_zona_postal;
	
	@Column(name="res_tmu_cod_mun", nullable=true, unique=false)
	private Integer res_tmu_cod_mun;
	
	@Column(name="res_cnpj_sede", nullable=false, unique=false, scale=200)
	private String res_cnpj_sede;
	
	@ManyToOne
    @JoinColumn(name="id_rucgeneral", nullable=true, insertable=false, updatable=false)
	private RucGeneral rucGeneral;
}
