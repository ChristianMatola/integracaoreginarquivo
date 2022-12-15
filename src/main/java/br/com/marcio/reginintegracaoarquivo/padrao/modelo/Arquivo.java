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

import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="arquivos", schema="integracaoregin")

@Getter @Setter @ToString @EqualsAndHashCode
public class Arquivo {
	@Id
	@SequenceGenerator(
			name="arquivoSeq", 
			sequenceName="arquivos_id_arquivo_seq", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "arquivoSeq")
	@Column(name="id_arquivo", columnDefinition="serial", unique=true, nullable=false)
	private Integer intIdArquivo;
	
	@Column(name="nome_arquivo", unique=false, nullable=false)
	private String  strNomeArquivo;
	
	@Column(name="nome_exibicao_arquivo", unique=false, nullable=true)
	private String  strNomeExibicaoArquivo;
	
	@Column(name="md5_arquivo", unique=false, nullable=false)
	private String  strMd5Arquivo;

	@Column(name="caminho_arquivo", unique=false, nullable=false)
	private String strCaminhoArquivo;
	
	@Column(name="tamanho_arquivo", unique=false, nullable=false, columnDefinition="decimal")
	private BigDecimal decTamanho;
	
	@Column(name="tipo_medida_arquivo", unique=false, nullable=false)
	private String strTipoMedida;
	
	@Column(name="tipo_arquivo", unique=false, nullable=false)
	private String strTipoArquivo;

	@Column(name="dt_inclusao", unique=false, nullable=true)
	private Date dtInclusaoArquivo;	
	
	@Column(name="status_importacao", unique=false, nullable=true, scale = 50)
	private String strStatusImportacao;
	
	@Column(name="situacao", unique=false, nullable=false, scale = 1)
	private String strSituacao;
	
	@Column(name="id_usuario", unique=false, nullable=true)
	private Integer intIdUsuarioArquivo;
	
	@ManyToOne
	@JoinColumn(name = "id_usuario", nullable = true, insertable = false, updatable = false)
	private Usuario usuario;
	
	
}
