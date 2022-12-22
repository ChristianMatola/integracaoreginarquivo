package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Configuracao;

public interface ConfiguracaoRepositorio extends JpaRepository<Configuracao, Integer> {
	@Query(value="select c from Configuracao as c ")
	Configuracao obtemConfiguracao();
}
