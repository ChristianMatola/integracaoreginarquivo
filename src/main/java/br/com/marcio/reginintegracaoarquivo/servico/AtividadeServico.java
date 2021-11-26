package br.com.marcio.reginintegracaoarquivo.servico;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Atividade;
import br.com.marcio.reginintegracaoarquivo.repositorio.AtividadeRepositorio;

@Service
public class AtividadeServico {
	@Autowired
	private AtividadeRepositorio atividadeRepositorio;
	
	public Atividade obtemAtividade(BigDecimal decAtividade)
	{
		return atividadeRepositorio.findByDecAtividade(decAtividade);
	}
	
	public Atividade salvarAtividade(Atividade atividade)
	{
		return atividadeRepositorio.save(atividade);
	}
	
	public Integer verificaAtividadeExiste(BigDecimal decAtividade)
	{
		Integer intRet = 0;
		Atividade atividade = obtemAtividade(decAtividade);
		if (atividade != null)
			intRet = 1;
		
		return intRet;
			
	}
}
