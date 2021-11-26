package br.com.marcio.reginintegracaoarquivo.security.model;

import java.io.Serializable;

public class UsuarioPermissaoPk implements Serializable 
{

	private static final long serialVersionUID = 1536740573892156565L;
	
	private Integer intIdUsuarioPermissao;
	private Integer intIdPermissaoPermissao;
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public Integer getIntIdUsuarioPermissao() {
		return intIdUsuarioPermissao;
	}
	public Integer getIntIdPermissaoPermissao() {
		return intIdPermissaoPermissao;
	}

	public void setIntIdUsuarioPermissao(Integer intIdUsuarioPermissao) {
		this.intIdUsuarioPermissao = intIdUsuarioPermissao;
	}
	public void setIntIdPermissaoPermissao(Integer intIdPermissaoPermissao) {
		this.intIdPermissaoPermissao = intIdPermissaoPermissao;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((intIdPermissaoPermissao == null) ? 0 : intIdPermissaoPermissao.hashCode());
		result = prime * result + ((intIdUsuarioPermissao == null) ? 0 : intIdUsuarioPermissao.hashCode());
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
		UsuarioPermissaoPk other = (UsuarioPermissaoPk) obj;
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
		return true;
	}
	@Override
	public String toString() {
		return "UsuarioPermissaoPk [intIdUsuarioPermissao=" + intIdUsuarioPermissao + ", intIdPermissaoPermissao="
				+ intIdPermissaoPermissao + "]";
	}
	
		
}
