package br.com.marcio.reginintegracaoarquivo.util;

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
}
