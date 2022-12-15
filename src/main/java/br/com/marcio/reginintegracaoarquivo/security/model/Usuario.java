package br.com.marcio.reginintegracaoarquivo.security.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(schema = "integracaoregin", name = "usuarios")
@Getter @Setter @EqualsAndHashCode @ToString
public class Usuario {
	
	@Id
	@SequenceGenerator(
			name="usuarioSeq", 
			sequenceName="usuarios_id_usuario_seq", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "usuarioSeq")
	@Column(name="id_usuario", columnDefinition="serial", unique=true, nullable=false)
	private Integer intIdUsuario;
	
	@Column(name="nome_usuario", unique=false, nullable=false, length=100)
	private String strNomeUsuario;
	
	@Column(name="login_usuario", unique=true, nullable=false, length=20)
	private String strLoginUsuario;
	
	@Column(name="senha_usuario", unique=false, nullable=true, length=100)
	private String strSenhaUsuario;
	
	@Column(name="email_usuario", unique=false, nullable=false, length=100)
	private String strEmailUsuario;

	@Column(name="ativo_usuario", unique=false, nullable=false)
	private Boolean bolAtivoUsuario;
	
	@Column(name="id_area", unique=false, nullable=true)
	private Integer intAreaUsuario;

	@Column(name="tipo", unique=false, nullable=true)
	private Integer intTipoAreaUsuario;
	
}
