package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import java.math.BigDecimal;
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

import org.springframework.format.annotation.DateTimeFormat;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(schema = "integracaoregin", name = "ruc_general")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RucGeneral {
	@Id
	@SequenceGenerator(
			name="RucGeneralSeq", 
			sequenceName="ruc_general_id_rucgeneral", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "RucGeneralSeq")
	@Column(name = "id_rucgeneral", nullable = false, unique = true)
	private Integer intIdRucGeneral;

	@Column(name = "rge_pra_protocolo", nullable = false, unique = true, scale = 20)
	private String rgepraprotocolo;

	@Column(name = "rge_ruc", nullable = true, unique = false, scale = 15)
	private String rge_ruc;

	@Column(name = "rge_tge_ttip_reg", nullable = true, unique = false)
	private Integer rge_tge_ttip_reg;

	@Column
	private Integer rge_tge_vtip_reg;

	@Column(name = "rge_tge_ttip_ctrib", nullable = true, unique = false)
	private Integer rge_tge_ttip_ctrib;

	@Column(name = "rge_tge_vtip_ctrib", nullable = true, unique = false)
	private Integer rge_tge_vtip_ctrib;

	@Column(name = "rge_tge_ttip_pers", nullable = true, unique = false)
	private Integer rge_tge_ttip_pers;

	@Column(name = "rge_tge_vtip_pers", nullable = true, unique = false)
	private Integer rge_tge_vtip_pers;

	@Column(name = "rge_cgc_cpf", nullable = true, unique = false, scale = 14)
	private String rgecgccpf;

	@Column(name = "rge_tsc_sit_cad", nullable = true, unique = false)
	private Integer rge_tsc_sit_cad;

	@Column(name = "rge_opt_simp", nullable = true, unique = false, scale = 1)
	private String rge_opt_simp;

	@Column(name = "rge_tge_ttamanho", nullable = true, unique = false)
	private Integer rge_tge_ttamanho;

	@Column(name = "rge_tge_vtamanho", nullable = true, unique = false)
	private Integer rge_tge_vtamanho;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "rge_fec_ini_act_ec", nullable = true, unique = false)
	private Date rge_fec_ini_act_ec;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "rge_fec_sit_cad", nullable = true, unique = false)
	private Date rge_fec_sit_cad;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "rge_fec_actj", nullable = true, unique = false)
	private Date rge_fec_actj;

	@Column(name = "rge_tge_torig_actu", nullable = true, unique = false)
	private Integer rge_tge_torig_actu;

	@Column(name = "rge_tge_vorig_actu", nullable = true, unique = false)
	private Integer rge_tge_vorig_actu;

	@Column(name = "rge_tus_cod_usr", nullable = true, unique = false, scale = 15)
	private String rge_tus_cod_usr;

	@Column(name = "rge_tge_vtip_insc", nullable = true, unique = false)
	private Integer rge_tge_vtip_insc;

	@Column(name = "rge_nomb", nullable = true, unique = false, scale = 500)
	private String rgenomb;

	@Column(name = "rge_tae_cod_actvd", nullable = true, unique = false)
	private Integer rge_tae_cod_actvd;

	@Column(name = "rge_tuf_cod_uf", nullable = true, unique = false, scale = 2)
	private String rge_tuf_cod_uf;

	@Column(name = "rge_mot_baixa_rfb", nullable = true, unique = false, scale = 5)
	private String rge_mot_baixa_rfb;
	
	@Column(name = "id_Arquivo", nullable = false)
	private Integer intIdArquivo;

	@Column(name = "status_importacao", nullable = true, unique = false)
	private String strStatusImportacao;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "data_importacao", nullable = false, unique = false)
	private Date dtaImportacao;

	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name = "data_gravacao", nullable = false, unique = false)
	private Date dtaGravacao;

	@Column(name = "funcao", nullable = false, unique = false)
	private Integer intFuncao;

	@DateTimeFormat(pattern = "dd/MM/yyyy hh:mm:ss")
	@Column(name = "data_finalizacao", nullable = true, unique = false)
	private Date dtaFinalizacao;

	@Column(name = "status_analise", nullable = true, unique = false)
	private String strStatusAnalise;

	@Column(name = "id_erro", nullable = true, unique = false)
	private Integer intIdErro;
	
	@Column(name="cadastrogeral_aise", nullable = true)
	private BigDecimal decCadastroGeralAise;

	/*
	 * @ManyToOne
	 * 
	 * @JoinColumn(name="id_erro", nullable=true, insertable=false, updatable=false)
	 * private ErroImportacao erroImportacao;
	 */
	@ManyToOne
	@JoinColumn(name = "id_arquivo", nullable = false, insertable = false, updatable = false)
	private Arquivo arquivo;
}
