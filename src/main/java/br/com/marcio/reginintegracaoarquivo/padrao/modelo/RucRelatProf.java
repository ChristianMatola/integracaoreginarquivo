package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import java.util.Date;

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
@Table(schema = "integracaoregin", name = "ruc_relat_prof")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RucRelatProf {
	@Id
	@SequenceGenerator(
			name="RucRelatProfSeq", 
			sequenceName="ruc_relat_prof_id_rucrelatprof", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "RucRelatProfSeq")
	@Column(name="id_rucrelatprof", nullable=false, unique=true)
	private Integer intIdRelatProf;
	
	@Column(name="id_rucgeneral", nullable=false, unique=false)
	private Integer intIdRucGeneral;
	
	@Column(name="rrp_rge_pra_protocolo", scale=20)
	private String rrprgepraprotocolo;
	
	@Column(name="rrp_cgc_cpf_secd", scale=14)
	private String rrp_cgc_cpf_secd;
	
	@Column
	private Integer rrp_tge_vtip_relac;
	
	@Column
	private Date rrp_fec_inic_part;
	
	@Column
	private Date rrp_fec_fin_part;
	
	@Column(name="rrp_crc_ctdr", scale=8)
	private String rrp_crc_ctdr;
	
	@Column(name="rrp_uf_crc_ctdr", scale=2)
	private String rrp_uf_crc_ctdr;
	
	@Column
	private Integer rrp_ubic_libr_fisc;
	
	@Column
	private Integer rrp_tge_vsit_empl;
	
	@Column
	private Date rrp_fec_actl;
	
	@Column
	private Integer rrp_porc_part;
	
	@Column
	private Integer rrp_porc_cap_vota;
	
	@Column
	private Integer rrp_tip_doc;
	
	@Column
	private Integer rrp_tge_vcod_qual;
	
	@Column(name="rrp_cedu_prof", scale=20)
	private String rrp_cedu_prof;
	
	@Column(name="rrp_desc_doc", scale=250)
	private String rrp_desc_doc;
	
	@Column(name="rrp_tus_cod_usr", scale=15)
	private String rrp_tus_cod_usr;
	
	@Column(name="rrp_cnpj_vacio", scale=14)
	private String rrp_cnpj_vacio;

	@ManyToOne
    @JoinColumn(name="id_rucgeneral", nullable=true, insertable=false, updatable=false)
	private RucGeneral rucGeneral;
}
