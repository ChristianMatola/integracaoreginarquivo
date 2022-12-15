package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Temporal;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*@Entity
@Table(schema="importacaoregin", name="psc_prot_evento_rfb")
@Getter @Setter @EqualsAndHashCode @ToString*/
public class PscRegistraArquivo {
	
    private Integer intIdPscRegistraArquivo;
    private String  PRA_PROTOCOLO;
    private String  PRA_CNPJ;
    private String  PRA_NIRE;
    private String  PRA_RUC;
    private Integer PRA_STATUS;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date    PRA_FEC_INC;
}
