package br.com.marcio.reginintegracaoarquivo.security.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;


@Entity
//@Table(name="permissoes", schema="dbnova_integracao")
@Table(name="permissoes", schema="integracaoregin")
@Getter @Setter
public class Permissao 
{
	@Id
	@SequenceGenerator(
			name="permissaoSeq", 
			sequenceName="permissoes_id_permissao_seq", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "permissaoSeq")
	@Column(name="id_permissao", columnDefinition="serial", unique=true, nullable=false)
	private Integer intIdPermissao;
	
	@Column(name="nome_permissao", unique=false, nullable=false, length=100)
	private String strNomePermissao;
	
	@Column(name="nome_tela", unique=false, nullable=false, length=100)
	private String strNomeTela;
}
