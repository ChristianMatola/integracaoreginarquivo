package br.com.marcio.reginintegracaoarquivo.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.TipoPessoa;
import br.com.marcio.reginintegracaoarquivo.repositorio.TipoPessoaRepositorio;


@Service
public class TipoPessoaServico {

	@Autowired
	TipoPessoaRepositorio tipoPessoaDao;
	
	public TipoPessoa obtemTipoPessoa(Integer codigo)
	{
		return tipoPessoaDao.findTipoPessoaByIntIdTipoPessoa(codigo);
	}
	
}
