																																																																	package br.com.marcio.reginintegracaoarquivo.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.RucRelatProf;
import br.com.marcio.reginintegracaoarquivo.modelo.elotech.ContratoSocial;
import br.com.marcio.reginintegracaoarquivo.modelo.elotech.ContratoSocialPessoa;
import br.com.marcio.reginintegracaoarquivo.repositorio.ContratoSocialPessoaRepositorio;
import br.com.marcio.reginintegracaoarquivo.util.Utilidade;


@Service
public class ContratoSocialPessoaServico {

	@Autowired
	private ContratoSocialPessoaRepositorio contratoSocialPessoaDao;

	@Autowired
	private TipoRepresentanteServico tipoRepresentanteService;
	
	@Autowired
	private RucRelatProfServico rucRelatProfService;
	
	@Autowired
	private PessoaServico pessoaService;
	
	@Autowired
	private ContratoSocialServico contratoSocialService;
	
	public Integer obtemContratoSocialSequencial()
	{
		return contratoSocialPessoaDao.findContratoSocialCodigoBySequencial();
	}
	
	public Integer verficaExisteContratoSocial(BigDecimal decCadastroGeral, BigDecimal decPessoa)
	{
		return contratoSocialPessoaDao.findTotalCadastro(decCadastroGeral, decPessoa);
	}
	
	
	public ContratoSocialPessoa salvarContratoSocialPessoa(ContratoSocialPessoa contratoSocialPessoa)
	{
		try {
			contratoSocialPessoa = contratoSocialPessoaDao.save(contratoSocialPessoa);
					
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ContratoSocialPessoa [SalvarContratoSocialPessoa] - " + e.getCause().getMessage(), "E");
		}
		return contratoSocialPessoa;
	}
	
	public void salvarContratoSocialPessoa(Integer intIdRucGeneral, BigDecimal idCadastroGeral, ContratoSocial contratoSocial)
	{
		List<RucRelatProf> lstRucRelatProf = rucRelatProfService.obtemRucRelatProf(intIdRucGeneral);

		Integer intContador = 1;
		for (Iterator iterator = lstRucRelatProf.iterator(); iterator.hasNext();) 
		{
			RucRelatProf rucRelatProf = (RucRelatProf) iterator.next();
			Integer intTotal = verficaExisteContratoSocial(idCadastroGeral, pessoaService.obtemPessoa(rucRelatProf.getRrp_cgc_cpf_secd().trim()).get(0).getDecPessoa());
			if (intTotal == 0)
			{
				ContratoSocialPessoa contratoSocialPessoa = 
						   new ContratoSocialPessoa(idCadastroGeral, 
								   pessoaService.obtemPessoa(rucRelatProf.getRrp_cgc_cpf_secd().trim()).get(0).getDecPessoa(), 
								   new BigDecimal(intContador.toString()), 
								   new BigDecimal(rucRelatProf.getRrp_porc_part()).divide(new BigDecimal("100")), 
								   (intContador == 1 ? "S" : "N"), 
								   new BigDecimal(tipoRepresentanteService.obtemTipoRepresentante(rucRelatProf.getRrp_tge_vtip_relac()).getIntTipoSocio().toString()),
								   new BigDecimal(obtemContratoSocialSequencial().toString()),
								   contratoSocial.getIdkey()
								  );
				salvarContratoSocialPessoa(contratoSocialPessoa);
			}
			intContador++;
		}
	}
	
	public BigDecimal excluirCadastroSocialPessoa(BigDecimal idCadastroGeral)
	{
		try {
			contratoSocialPessoaDao.deleteAll(contratoSocialPessoaDao.findContratoSociaoByCadastrogeral(idCadastroGeral));
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ContratoSocialPessoa [ExcluirCadastroSocialPessoa] - " + e.getCause().getMessage(), "E");
		}
		
		return idCadastroGeral;
	}
	
	public void alterarContratoSocialPessoa(Integer intIdRucGeneral, BigDecimal idCadastroGeral)
	{
		List<RucRelatProf> lstRucRelatProf = rucRelatProfService.obtemRucRelatProf(intIdRucGeneral);

		idCadastroGeral = excluirCadastroSocialPessoa(idCadastroGeral);
		
		Integer intContador = 1;
		for (Iterator iterator = lstRucRelatProf.iterator(); iterator.hasNext();) 
		{
			RucRelatProf rucRelatProf = (RucRelatProf) iterator.next();
			ContratoSocialPessoa contratoSocialPessoa = new ContratoSocialPessoa();
			contratoSocialPessoa.setCadastrogeral(idCadastroGeral);
			contratoSocialPessoa.setPessoa(pessoaService.obtemPessoa(rucRelatProf.getRrp_cgc_cpf_secd().trim()).get(0).getDecPessoa());
			contratoSocialPessoa.setSequencia(new BigDecimal(intContador.toString()));
			contratoSocialPessoa.setPercentualcapital(new BigDecimal((rucRelatProf.getRrp_porc_part()/100)));
			contratoSocialPessoa.setResponsavel((intContador == 1 ? "S" : "N"));
			contratoSocialPessoa.setTiposocio(new BigDecimal(tipoRepresentanteService.obtemTipoRepresentante(rucRelatProf.getRrp_tge_vtip_relac()).getIntTipoSocio().toString()));
			contratoSocialPessoa.setIdsocioiss(new BigDecimal(obtemContratoSocialSequencial().toString()));
			contratoSocialPessoa.setTribcontratosocial_idkey(contratoSocialService.obtemContratoSocial(idCadastroGeral).getIdkey());

			System.out.println(contratoSocialPessoa.toString());
			salvarContratoSocialPessoa(contratoSocialPessoa);
			intContador++;
		}
	}
}
