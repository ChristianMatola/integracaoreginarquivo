package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Configuracao;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.ConfiguracaoRepositorio;

@Service
public class ConfiguracaoServico {

	@Autowired
	ConfiguracaoRepositorio configuracaoRepositorio;
	
		
	public Configuracao obtemConfiguracao() {
		return configuracaoRepositorio.obtemConfiguracao();
	}
}

