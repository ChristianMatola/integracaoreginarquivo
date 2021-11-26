package br.com.marcio.reginintegracaoarquivo.servico;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.TipoEmpresa;
import br.com.marcio.reginintegracaoarquivo.repositorio.TipoEmpresaRepositorio;

@Service
public class TipoEmpresaServico {

	@Autowired
	private TipoEmpresaRepositorio tipoEmpresaDao;
	
	public TipoEmpresa obtemTipoEmpresa(Integer codigo)
	{
		return tipoEmpresaDao.findTipoEmpresaByIntTipoEmpresa(codigo);
	}
	
	public List<TipoEmpresa> obtemTipoEmpresa(){
		return tipoEmpresaDao.findAll();
	}
	
	public TipoEmpresa salvaTipoEmpresa(TipoEmpresa tipoEmpresa) {
		return tipoEmpresaDao.save(tipoEmpresa);
	}
}
