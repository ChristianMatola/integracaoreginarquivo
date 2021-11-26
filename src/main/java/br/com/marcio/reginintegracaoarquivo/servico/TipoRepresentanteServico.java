package br.com.marcio.reginintegracaoarquivo.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.TipoRepresentante;
import br.com.marcio.reginintegracaoarquivo.repositorio.TipoRepresentanteRepositorio;


@Service
public class TipoRepresentanteServico {
	
	@Autowired
	private TipoRepresentanteRepositorio tipoRepresentanteDao;
	
	public TipoRepresentante obtemTipoRepresentante(Integer intTipoRepresentante)
	{
		return tipoRepresentanteDao.findTipoRepresentanteByIntTipoRepresentante(intTipoRepresentante);
	}
	
}
