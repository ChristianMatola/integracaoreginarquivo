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

import org.springframework.format.annotation.DateTimeFormat;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(schema="integracaoregin", name="psc_protocolo_instituicao")
@Getter @Setter @EqualsAndHashCode @ToString
public class PscProtocoloInstituicao {
	
	@Id
	@SequenceGenerator(
			name="pscProtocoloInstituicaoSeq", 
			sequenceName="psc_protocolo_instituicao_id_pscprotocoloinstituicao", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "pscProtocoloInstituicao")
	@Column(name="id_pscprotocoloinstituicao", nullable=false, unique=true)
	private Integer intIdPscProtocoloInstituicao;
	
	@Column(name="id_rucgeneral", nullable=false, unique=false)
    private Integer intIdRucGeneral;
	
	@Column(nullable=false, unique=false, scale=20)
    private String  ppi_pro_protocolo;
	
	@Column
	@DateTimeFormat(pattern = "dd/MM/yyyy")
    private Date ppi_fec_envio;
	
	@Column
	@DateTimeFormat(pattern = "dd/MM/yyyy")
    private Date  ppi_fec_respuesta;
	
	@Column
    private String  ppi_tig_tin_cnpj;
	
	@Column
    private Integer ppi_tig_tge_tip_tab;
	
	@Column
    private Integer ppi_tig_tge_cod_tip_tab;
	
	@Column
    private Integer ppi_status_pesquisa;
	
	@Column
    private String  ppi_desc_pesquisa;
	
	@ManyToOne
    @JoinColumn(name="id_rucgeneral", nullable=true, insertable=false, updatable=false)
	private RucGeneral rucGeneral;

}
