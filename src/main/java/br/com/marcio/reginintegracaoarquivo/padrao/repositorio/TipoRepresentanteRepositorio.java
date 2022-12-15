package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TipoRepresentante;

public interface TipoRepresentanteRepositorio extends JpaRepository<TipoRepresentante, Integer> {
	TipoRepresentante findTipoRepresentanteByIntTipoRepresentante(Integer intTipoRepresentante);
}
