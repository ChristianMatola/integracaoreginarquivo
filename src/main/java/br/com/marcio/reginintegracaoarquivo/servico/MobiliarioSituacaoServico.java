package br.com.marcio.reginintegracaoarquivo.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.MobiliarioSituacao;
import br.com.marcio.reginintegracaoarquivo.repositorio.MobiliarioSituacaoRepositorio;
import br.com.marcio.reginintegracaoarquivo.util.Utilidade;

@Service
public class MobiliarioSituacaoServico {

	@Autowired
	MobiliarioSituacaoRepositorio mobiliarioSituacaoDao;
	
	public MobiliarioSituacao salvarMobiliarioSituacao(MobiliarioSituacao mobiliarioSituacao)
	{
		try {
			mobiliarioSituacaoDao.atualizaAtualNao(mobiliarioSituacao.getCadastrogeral());
			mobiliarioSituacao = mobiliarioSituacaoDao.save(mobiliarioSituacao);
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " MobiliarioSituacao [SalvarMobiliarioSituacao] - " + e.getCause().getMessage(), "E");
		}
		return mobiliarioSituacao;
	}
	
	public void salvarMobiliarioSituacao(BigDecimal decIdCadastroGeral)
	{
		MobiliarioSituacao mobiliarioSituacao = new MobiliarioSituacao(
				decIdCadastroGeral,
			    new BigDecimal(mobiliarioSituacaoDao.findMaxSequencial(decIdCadastroGeral) + 1),
			    "S",
			    new BigDecimal("7"),
		 	    new Date(),
		 	    "REGIN",
			    new BigDecimal("1")
			    );
		salvarMobiliarioSituacao(mobiliarioSituacao);
	}
}
