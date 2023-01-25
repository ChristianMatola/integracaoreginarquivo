																																																																	package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucRelatProf;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContratoSocial;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContratoSocialPessoa;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.ContratoSocialPessoaRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;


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
			System.out.println(e.getCause().getMessage());
		}
		return contratoSocialPessoa;
	}
	
	public void salvarContratoSocialPessoa(Integer intIdRucGeneral, BigDecimal idCadastroGeral, ContratoSocial contratoSocial)
	{
		List<RucRelatProf> lstRucRelatProf = rucRelatProfService.obtemRucRelatProf(intIdRucGeneral);

		Integer intContador = 1;
		try {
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
			
		} catch (Exception e) {
			System.out.println(Calendar.getInstance().getTime() + " ContratoSocial [SalvarContratoSocialPessoa #1] - " + e.getCause().getMessage());
		}
	}
	
	public BigDecimal excluirCadastroSocialPessoa(BigDecimal idCadastroGeral)
	{
		try {
			List<ContratoSocialPessoa> lstCadastroSocialPessoa = contratoSocialPessoaDao.findContratoSociaoByCadastrogeral(idCadastroGeral);
			for (ContratoSocialPessoa contratoSocialPessoa : lstCadastroSocialPessoa) {
				contratoSocialPessoaDao.delete(contratoSocialPessoa);
				contratoSocialPessoaDao.flush();
			}
			
			//contratoSocialPessoaDao.deleteByCadastrogeral(idCadastroGeral);
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ContratoSocialPessoa [ExcluirCadastroSocialPessoa] - " + e.getCause().getMessage(), "E");
		}
		
		return idCadastroGeral;
	}
	
	@SuppressWarnings({ "unused", "unused" })
	public void alterarContratoSocialPessoa(Integer intIdRucGeneral, BigDecimal idCadastroGeral)
	{
		List<RucRelatProf> lstRucRelatProf = rucRelatProfService.obtemRucRelatProf(intIdRucGeneral);

		idCadastroGeral = excluirCadastroSocialPessoa(idCadastroGeral);
		
		Integer intContador = 1;
		List<ContratoSocialPessoa> lstContratoSocialPessoa = new ArrayList<>();
		try {
			
			for (Iterator<RucRelatProf> iterator = lstRucRelatProf.iterator(); iterator.hasNext();) 
			{
				RucRelatProf rucRelatProf = (RucRelatProf) iterator.next();
				//Verifica se a atividade existe no cadastro
				//Integer intTemCadastro = verficaExisteContratoSocial(idCadastroGeral, pessoaService.obtemPessoa(rucRelatProf.getRrp_cgc_cpf_secd().trim()).get(0).getDecPessoa());
				//if (intTemCadastro == 0)
				//{
					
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
				lstContratoSocialPessoa.add(contratoSocialPessoa);
			//}
			intContador++;
		}
		contratoSocialPessoaDao.saveAll(lstContratoSocialPessoa);
		} catch (ObjectOptimisticLockingFailureException e) {
			System.out.println(Calendar.getInstance().getTime() + " ContratoSocial [SalvarContratoSocialPessoa #2] - " + e.getCause().getMessage());
			contratoSocialPessoaDao.saveAll(lstContratoSocialPessoa);
			System.out.println(Calendar.getInstance().getTime() + " ContratoSocial [SalvarContratoSocialPessoa #3] - " + e.getCause().getMessage());
		}

		//salvarContratoSocialPessoa(contratoSocialPessoa);
	}
}
