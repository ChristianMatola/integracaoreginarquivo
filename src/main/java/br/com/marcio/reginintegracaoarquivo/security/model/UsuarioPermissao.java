package br.com.marcio.reginintegracaoarquivo.security.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
//@Table(name="permissoesusuarios", schema="dbnova_integracao")
@Table(name="permissoesusuarios", schema="integracaoregin")
@IdClass(UsuarioPermissaoPk.class)
public class UsuarioPermissao implements Serializable
{

	private static final long serialVersionUID = -8623539099638934885L;

	@Id
	@Column(name="id_usuario", nullable=false, unique=false)
	private Integer intIdUsuarioPermissao;
	
	@Id
	@Column(name="id_permissao", nullable=false, unique=false)
	private Integer intIdPermissaoPermissao;
	
	@ManyToOne
    @JoinColumn(name="id_usuario", nullable=true, insertable=false, updatable=false) 
	private Usuario usuario;
	
	@ManyToOne
    @JoinColumn(name="id_permissao", nullable=true, insertable=false, updatable=false)
	private Permissao permissao;

	public Integer getIntIdUsuarioPermissao() {
		return intIdUsuarioPermissao;
	}

	public Integer getIntIdPermissaoPermissao() {
		return intIdPermissaoPermissao;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public Permissao getPermissao() {
		return permissao;
	}

	public void setIntIdUsuarioPermissao(Integer intIdUsuarioPermissao) {
		this.intIdUsuarioPermissao = intIdUsuarioPermissao;
	}

	public void setIntIdPermissaoPermissao(Integer intIdPermissaoPermissao) {
		this.intIdPermissaoPermissao = intIdPermissaoPermissao;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public void setPermissao(Permissao permissao) {
		this.permissao = permissao;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((intIdPermissaoPermissao == null) ? 0 : intIdPermissaoPermissao.hashCode());
		result = prime * result + ((intIdUsuarioPermissao == null) ? 0 : intIdUsuarioPermissao.hashCode());
		result = prime * result + ((permissao == null) ? 0 : permissao.hashCode());
		result = prime * result + ((usuario == null) ? 0 : usuario.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UsuarioPermissao other = (UsuarioPermissao) obj;
		if (intIdPermissaoPermissao == null) {
			if (other.intIdPermissaoPermissao != null)
				return false;
		} else if (!intIdPermissaoPermissao.equals(other.intIdPermissaoPermissao))
			return false;
		if (intIdUsuarioPermissao == null) {
			if (other.intIdUsuarioPermissao != null)
				return false;
		} else if (!intIdUsuarioPermissao.equals(other.intIdUsuarioPermissao))
			return false;
		if (permissao == null) {
			if (other.permissao != null)
				return false;
		} else if (!permissao.equals(other.permissao))
			return false;
		if (usuario == null) {
			if (other.usuario != null)
				return false;
		} else if (!usuario.equals(other.usuario))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "UsuarioPermissao [intIdUsuarioPermissao=" + intIdUsuarioPermissao + ", intIdPermissaoPermissao="
				+ intIdPermissaoPermissao + ", usuario=" + usuario + ", permissao=" + permissao + "]";
	}
	
}
