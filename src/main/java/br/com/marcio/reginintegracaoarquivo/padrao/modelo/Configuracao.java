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

import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="configuracoes", schema="integracaoregin")
@Getter @Setter @ToString @EqualsAndHashCode
public class Configuracao {
	@Id
	@SequenceGenerator(
			name="configuracaoSeq", 
			sequenceName="configuracoes_id_configuracao_seq", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "configuracaoSeq")
	@Column(name="id_configuracao", columnDefinition="serial", unique=true, nullable=false)
	private Integer intIdConfiguracao;
	
	@Column(name="id_cidade_cliente", unique=true, nullable=true)
	private BigDecimal intIdCidadeCliente;
	
	@Column(name="caminho_upload_arquivo", unique=false, nullable=true)
	private String  strCaminhoUploadArquivo;
	
	@Column(name="nome_cidade", unique=false, nullable=true)
	private String strNomeCidade;
	
	@Column(name="id_situacao_mobiliario", unique=false, nullable=true)
	private Integer intIdSituacaoMobiliario;
}
