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
@Table(schema="integracaoregin", name="psc_prot_evento_rfb")
@Getter @Setter @ToString @EqualsAndHashCode
public class PscProtEventoRfb {
	
	@Id
	@SequenceGenerator(
			name="pscproteventorfbSeq", 
			sequenceName="psc_prot_evento_rfb_id_pscproteventorfb", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "pscproteventorfbSeq")
	@Column(name="id_pscproteventorfb", nullable=false, unique=true)
	private Integer intPcsProtEventoRfb;
	
	@Column(name="id_rucgeneral", nullable=false, unique=false)
    private Integer intIdRucgeneral;
	
	@Column(name="pev_pro_protocolo", nullable=false, unique=false, scale=20)
    private String pevproprotocolo;
	
	@Column
    private Integer pev_cod_evento;
	
	@Column
    private String pev_nome_evento;
	
	@ManyToOne
    @JoinColumn(name="id_rucgeneral", nullable=true, insertable=false, updatable=false)
	private RucGeneral rucGeneral;		

}
