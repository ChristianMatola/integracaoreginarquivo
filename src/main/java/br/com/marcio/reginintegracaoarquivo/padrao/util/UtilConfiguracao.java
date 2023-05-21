package br.com.marcio.reginintegracaoarquivo.padrao.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class UtilConfiguracao {
		
	public static String caminho_relatorio;
	@Value("${path.relatorios}")
	public void setCaminhoRelatorio(String caminho_relatorio) {
		this.caminho_relatorio = caminho_relatorio;
	}
	public String getCaminhoRelatorio() {
		return this.caminho_relatorio;
	}
	/*
	public static Integer codigoCidade;
	@Value("${codigocidade}")
	public void setCodigoCidade(Integer codigoCidade) {
		this.codigoCidade = codigoCidade;
	}
	public Integer getCodigoCidade() {
		return this.codigoCidade;
	}
	*//*
	public static Integer cliente;
	@Value("${cliente}")
	public void setCliente(Integer cliente) {
		this.cliente = cliente;
	}
	public Integer getCliente() {
		return this.cliente;
	}*/
	
	public static String lic_cliente;
	@Value("${lic.cliente}")
	public void setLicCliente(String lic_cliente) {
		this.lic_cliente = lic_cliente;
	}
	public String getLicCliente() {
		return this.lic_cliente;
	}
	
	public static String lic_sistema;
	@Value("${lic.sistema}")
	public void setLicSistema(String lic_sistema) {
		this.lic_sistema = lic_sistema;
	}
	public String getLicSistema() {
		return this.lic_sistema;
	}
}
