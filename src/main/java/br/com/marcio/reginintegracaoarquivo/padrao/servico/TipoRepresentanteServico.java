package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TipoRepresentante;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.TipoRepresentanteRepositorio;


@Service
public class TipoRepresentanteServico {
	
	@Autowired
	private TipoRepresentanteRepositorio tipoRepresentanteDao;
	
	public TipoRepresentante obtemTipoRepresentante(Integer intTipoRepresentante)
	{
		return tipoRepresentanteDao.findTipoRepresentanteByIntTipoRepresentante(intTipoRepresentante);
	}
	
}
