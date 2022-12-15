package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/*@Entity
@Table(schema = "integracaoregin", name = "pscproteventorfb")
@Getter
@Setter
@EqualsAndHashCode
@ToString*/
public class PscRespostaInstituicao {
	private String PRI_PRA_PROTOCOLO;
	private String PRI_TIN_CNPJ;
	private String PRI_ISS;
	private String PRI_IPTU;
	private Integer PRI_STATUS;
	private Date PRI_FEC_ATUAL;
	private Date PRI_FEC_EXTRACAO;
	private Date PRI_FEC_RETORNO;
	private String PRI_TIR_CPF_RESP;
	private String PRI_ALVARA;
	private String PRI_ALVARA_VIG;
	private String PRI_TX_ZONEAMENTO;
	private String PRI_TX_CATEGORIA_USO;
	private Integer PRI_STATUS_NVISA;
	private Integer PRI_STATUS_VISA;
	private Integer PRI_FLAG_VIGILANCIA;
	private String PRI_NOME_APROVADO;
}
