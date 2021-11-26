package br.com.marcio.reginintegracaoarquivo.security.dto;

public class AutoridadeDto {
	
	public AutoridadeDto(String autoridade) {
		super();
		Autoridade = autoridade;
	}
	
	private String Autoridade;

	public String getAutoridade() {
		return Autoridade;
	}

	public void setAutoridade(String autoridade) {
		Autoridade = autoridade;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((Autoridade == null) ? 0 : Autoridade.hashCode());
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
		AutoridadeDto other = (AutoridadeDto) obj;
		if (Autoridade == null) {
			if (other.Autoridade != null)
				return false;
		} else if (!Autoridade.equals(other.Autoridade))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "AutoridadeDto [Autoridade=" + Autoridade + "]";
	}
	
}
