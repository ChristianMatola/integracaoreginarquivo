package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.MobiliarioSituacao;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.MobiliarioSituacaoRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.UtilConfiguracao;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;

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
	
	public void salvarMobiliarioSituacao(BigDecimal decIdCadastroGeral, Integer intIdSituacao)
	{
		/*Rever aqui*/
		MobiliarioSituacao mobiliarioSituacao = new MobiliarioSituacao(
				decIdCadastroGeral,
			    new BigDecimal(mobiliarioSituacaoDao.findMaxSequencial(decIdCadastroGeral) + 1),
			    "S",
			    new BigDecimal(intIdSituacao), 
			    /*(UtilConfiguracao.cliente == 1 ? new BigDecimal("7") : new BigDecimal("1")),*/
		 	    new Date(),
		 	    "REGIN",
			    new BigDecimal("1")
			    );
		salvarMobiliarioSituacao(mobiliarioSituacao);
	}
	public void salvarMobiliarioBaixado(BigDecimal decIdCadastroGeral, RucGeneral rucGeneral)
	{
		MobiliarioSituacao mobiliarioSituacao = new MobiliarioSituacao(
				decIdCadastroGeral,
				new BigDecimal(mobiliarioSituacaoDao.findMaxSequencial(decIdCadastroGeral) + 1),
				"S",
				new BigDecimal("3"),
				new Date(),
				"REGIN",
				new BigDecimal("1"),
				"BAIXA SOLICITADA PELO REGIN - PROTOCOLO[" + rucGeneral.getRgepraprotocolo() + "]"
				);
		salvarMobiliarioSituacao(mobiliarioSituacao);
	}
}
