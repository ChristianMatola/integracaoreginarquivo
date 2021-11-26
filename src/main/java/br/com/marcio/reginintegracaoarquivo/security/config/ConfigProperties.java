package br.com.marcio.reginintegracaoarquivo.security.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConfigProperties {

	public static String uploadCaminhoArquivo;

	@Value("${upload.caminhoarquivo}")
	public void setDatabase(String caminhoarquivo) {
		uploadCaminhoArquivo = caminhoarquivo;
	}
}
