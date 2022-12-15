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
@Table(schema="integracaoregin", name="ruc_actv_econ")
@Getter @Setter @ToString @EqualsAndHashCode
public class RucActvEcon {
	@Id
	@SequenceGenerator(
			name="rucActvEconSeq", 
			sequenceName="ruc_actv_econ_id_rucactvecon", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "rucActvEconSeq")
	@Column(name="id_rucactvecon", nullable=false)
	private Integer    intIdRucactvecon;
	
	@Column(name="id_rucgeneral", nullable=false)
    private Integer    intIdRucGeneral;
	
	@Column(name="rae_rge_pra_protocolo", nullable=false, unique=false, length=20)
    private String     rae_rge_pra_protocolo;
	
	@Column(name="rae_tae_cod_actvd", nullable=true, length=7)
    private String     rae_tae_cod_actvd;
	
	@Column(name="rae_calif_actv", nullable=true, length=1)
    private String     rae_calif_actv;
	
	@Column(name="rae_porcent", nullable=true)
    private BigDecimal rae_porcent;
	
	@DateTimeFormat(pattern = "dd/MM/yyyy")
	@Column(name="rae_fec_actl", nullable=true)
    private Date       rae_fec_actl;
	
	@Column(name="rae_tus_cod_usr", nullable=true, length=15)
    private String     rae_tus_cod_usr;
	
	@ManyToOne
    @JoinColumn(name="id_rucgeneral", nullable=true, insertable=false, updatable=false)
	private RucGeneral rucGeneral;
}
