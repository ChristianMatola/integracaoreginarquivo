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
import javax.xml.bind.annotation.XmlElement;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(schema = "integracaoregin", name = "ruc_prof")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RucProf {
	@Id
	@SequenceGenerator(
			name="RucProfSeq", 
			sequenceName="ruc_prof_id_rucprof", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "RucProfSeq")
	@Column(name = "id_rucprof", nullable = false, unique = true)
	private Integer intIdRucProf;

	@Column(name = "id_rucgeneral", nullable = false, unique = false)
	private Integer intIdRucGeneral;

	@Column(name = "rpr_rge_pra_protocolo", nullable = false, unique = false, scale = 20)
	private String rprrgepraprotocolo;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column
	private Date rpr_fec_const_nasc;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column
	private String rpr_num_reg_merc;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column
	private Date rpr_fec_reg_merc;

	@Column
	private Integer rpr_tge_ttip_doc;

	@Column
	private Integer rpr_tge_vtip_doc;

	@Column(name = "rpr_num_doc_ident", nullable = false, unique = false, scale = 15)
	private String rpr_num_doc_ident;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column
	private Date rpr_fec_emi_doc_id;

	@Column
	private Integer rpr_sexo;

	@Column(name = "rpr_nume", nullable = false, unique = false, scale = 8)
	private String rpr_nume;

	@Column(scale = 200)
	private String rpr_caja_po;

	@Column
	private String rpr_zona_caja_po;

	@Column
	private Integer rpr_tge_tpais;

	@Column
	private Integer rpr_tge_vpais;

	@Column(name = "rpr_emis_doc_ident", nullable = false, unique = false, scale = 40)
	private String rpr_emis_doc_ident;

	@Column(name = "rpr_ident_comp", nullable = false, unique = false, scale = 200)
	private String rpr_ident_comp;

	@Column
	private String rpr_refer;

	@Column(name = "rpr_ttl_tip_logradouro", nullable = false, unique = false, scale = 30)
	private String rpr_ttl_tip_logradouro;

	@Column(name = "rpr_direccion", nullable = false, unique = false, scale = 60)
	private String rpr_direccion;

	@Column(name = "rpr_urbanizacion", nullable = false, unique = false, scale = 60)
	private String rpr_urbanizacion;

	@Column(name = "rpr_tes_cod_estado", nullable = false, unique = false, scale = 2)
	private String rpr_tes_cod_estado;

	@Column(name = "rpr_zona_postal", nullable = false, unique = false, scale = 8)
	private String rpr_zona_postal;

	@Column
	private Integer rpr_tmu_cod_mun;

	@Column(name = "rpr_cgc_cpf_secd", nullable = false, unique = false, scale = 15)
	private String rpr_cgc_cpf_secd;

	@Column
	private Integer rpr_tge_ttip_pers;

	@Column(name = "rpr_uf_emis", nullable = false, unique = false, scale = 2)
	private String rpr_uf_emis;

	@Column
	private Integer rpr_tge_vtip_pers;

	@Column(name = "rpr_nomb", nullable = false, unique = false, scale = 500)
	private String rpr_nomb;

	@Column(name = "rpr_ddd_tel", nullable = true, unique = false)
	private Integer rpr_ddd_tel;

	@Column(name = "rpr_num_tel", nullable = true, unique = false, scale = 20)
	private String rpr_num_tel;

	@XmlElement(name = "rpr_cnpj_vacio", required = false, nillable = true)
	@Column(name = "rpr_cnpj_vacio", nullable = true)
	private String rpr_cnpj_vacio;

	@Column
	private Integer rpr_nacionalidade;

	@XmlElement(name = "rpr_desc_municipio", required = false, nillable = true)
	@Column(name = "rpr_desc_municipio", nullable = false, unique = false, scale = 200)
	private String rpr_desc_municipio;

	@Column
	private Integer rpr_origem_endereco;

	@Column
	private String rpr_emancipacao;

	@ManyToOne
	@JoinColumn(name = "id_rucgeneral", nullable = true, insertable = false, updatable = false)
	private RucGeneral rucGeneral;
}
