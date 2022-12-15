package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TipoContribuinte;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.TipoContribuinteRepositorio;

@Service
public class TipoContribuinteServico {
	@Autowired
	private TipoContribuinteRepositorio tipoContribuinteDao;

	public TipoContribuinte obtemTipoContribuinte(Integer codigo)
	{
		return tipoContribuinteDao.findTipoContribuinteByIntTipoContribuinte(codigo);
	}
	
	public List<TipoContribuinte> obtemTipoContribuinte(){
		return tipoContribuinteDao.findAll();
	}
	
	public TipoContribuinte salvaTipoContribuinte(TipoContribuinte tipoContribuinte) {
		return tipoContribuinteDao.save(tipoContribuinte);
	}
}
