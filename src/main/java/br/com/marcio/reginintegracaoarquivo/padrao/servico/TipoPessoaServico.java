package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.TipoPessoa;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.TipoPessoaRepositorio;


@Service
public class TipoPessoaServico {

	@Autowired
	TipoPessoaRepositorio tipoPessoaDao;
	
	public TipoPessoa obtemTipoPessoa(Integer codigo)
	{
		return tipoPessoaDao.findTipoPessoaByIntIdTipoPessoa(codigo);
	}
	
}
