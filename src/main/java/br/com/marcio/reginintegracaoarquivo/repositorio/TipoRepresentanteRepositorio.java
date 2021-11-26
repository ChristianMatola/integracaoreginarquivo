package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.TipoRepresentante;

public interface TipoRepresentanteRepositorio extends JpaRepository<TipoRepresentante, Integer> {
	TipoRepresentante findTipoRepresentanteByIntTipoRepresentante(Integer intTipoRepresentante);
}
