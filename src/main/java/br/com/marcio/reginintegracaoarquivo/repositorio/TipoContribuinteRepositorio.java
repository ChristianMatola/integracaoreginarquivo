package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.TipoContribuinte;

public interface TipoContribuinteRepositorio extends JpaRepository<TipoContribuinte, Integer> 
{
	TipoContribuinte findTipoContribuinteByIntTipoContribuinte(Integer intTipoContribuinte);
	
}
