package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.TipoEmpresa;

public interface TipoEmpresaRepositorio extends JpaRepository<TipoEmpresa, Integer> 
{
	TipoEmpresa findTipoEmpresaByIntTipoEmpresa(Integer intTipoEmpresa);
}
