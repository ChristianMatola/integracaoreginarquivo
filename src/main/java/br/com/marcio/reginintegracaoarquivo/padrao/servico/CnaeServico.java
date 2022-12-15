package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Cnae;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.CnaeRepositorio;


@Service
public class CnaeServico {

	@Autowired
	private CnaeRepositorio cnaeDao;
	
	public Cnae obtemCnaeCodigo(String strCodigo)
	{
		return cnaeDao.findByCodigo(strCodigo);
	}
	
}
