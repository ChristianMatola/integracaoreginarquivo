package br.com.marcio.reginintegracaoarquivo.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Cnae;
import br.com.marcio.reginintegracaoarquivo.repositorio.CnaeRepositorio;


@Service
public class CnaeServico {

	@Autowired
	private CnaeRepositorio cnaeDao;
	
	public Cnae obtemCnaeCodigo(String strCodigo)
	{
		return cnaeDao.findByCodigo(strCodigo);
	}
	
}
