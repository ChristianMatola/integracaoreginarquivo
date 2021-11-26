package br.com.marcio.reginintegracaoarquivo.security.enumerator;

public enum UsuarioEnum {
	idUsuario(   1, "ID"  ,   "intIdUsuario"   , "inteiro", "digitar"),
	nomeUsuario( 2, "NOME",   "strNomeUsuario" , "texto"  , "digitar"),
	loginUsuario(3, "LOGIN",  "strLoginUsuario", "texto"  , "digitar"),
	emailUsuario(4, "E-MAIL", "strEmailUsuario", "texto"  , "digitar");

	private Integer intCodigo;
	private String strNome;
	private String strNomeCampo;
	private String strTipoCampo;
	private String strFormaPesquisa;

	private UsuarioEnum(Integer intCodigo, String strNome, String strNomeCampo, String strTipoCampo, String strFormaPesquisa) {
	this.intCodigo = intCodigo;
	this.strNome = strNome;
	this.strNomeCampo = strNomeCampo;
	this.strTipoCampo = strTipoCampo;
	this.strFormaPesquisa = strFormaPesquisa;
}

	public Integer getIntCodigo() {
		return intCodigo;
	}
	public void setIntCodigo(Integer intCodigo) {
		this.intCodigo = intCodigo;
	}
	
	public String getStrNome() {
		return strNome;
	}
	public void setStrNome(String strNome) {
		this.strNome = strNome;
	}

	public String getStrNomeCampo() {
		return strNomeCampo;
	}
	public void setStrNomeCampo(String strNomeCampo) {
		this.strNomeCampo = strNomeCampo;
	}

	public String getStrTipoCampo() {
		return strTipoCampo;
	}
	public void setStrTipoCampo(String strTipoCampo) {
		this.strTipoCampo = strTipoCampo;
	}

	public String getStrFormaPesquisa() {
		return strFormaPesquisa;
	}
	public void setStrFormaPesquisa(String strFormaPesquisa) {
		this.strFormaPesquisa = strFormaPesquisa;
	}
}
