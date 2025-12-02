package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Configuracao;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.PscProtEventoRfb;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucComp;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucProf;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.CadastroGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.CadastroMobiliario;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContratoSocial;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ObservacaoCadastro;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Pessoa;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;


@Service
public class ProcessaDadosServico {

	@Autowired
	RucGeneralServico rucGeneralServico;

	@Autowired
	RucEstabServico rucEstabServico;

	@Autowired
	RucProfServico rucProfServico;

	@Autowired
	RucCompServico rucCompServico;

	@Autowired
	PscProtEventoRfbServico pscProtEventoRfbServico;
	
	@Autowired
	private CadastroGeralServico cadastroGeralServico;

	@Autowired
	private CadastroMobiliarioServico cadastroMobiliarioServico;

	@Autowired
	private MobiliarioSituacaoServico mobiarioSituacaoServico;

	@Autowired
	private MobiliarioAtividadeServico mobiarioAtividadeServico;

	@Autowired
	private MobiliarioCnaeServico mobiarioCnaeServico;

	@Autowired
	private ContratoSocialServico contratoSocialServico;

	@Autowired
	private ContatoPessoaServico contatoPessoaServico;

	@Autowired
	private ContratoSocialPessoaServico contratoSocialPessoaServico;

	@Autowired
	private PessoaEnderecoServico pessoaEnderecoServico;

	@Autowired
	private PessoaServico pessoaServico;
	
	@Autowired
	private ConfiguracaoServico configuracaoService;
	
	@Autowired
	private ObservacaoCadastroServico observacaoCadastroServico;
	
	private Integer existeTipo209(List<PscProtEventoRfb> lstPscProtEventoRfb, Integer intForcar, String strCpfCnpj) {
		Integer intRet = 0; // 1 - Cadastra; 0 - não cadastra
		
		//Evento 209 é cadastro novo - troca de endereço
		
		//Varre os eventos para identificar o evendo 209. Se existir faz cadastro novo
		for (Iterator iterator = lstPscProtEventoRfb.iterator(); iterator.hasNext();) {
			PscProtEventoRfb pscProtEventoRfb = (PscProtEventoRfb) iterator.next();
			if (pscProtEventoRfb.getPev_cod_evento() == 209)
				intRet = 1;
		}
		
		//Não existindo evento 209 faz nova verificação, agora se existe algum cadastro com o CNPJ
		if (intRet == 0) {
			 Integer intTotal =  cadastroGeralServico.obtemTotalCadastros(strCpfCnpj.trim());
			 if (intTotal == 0) {
				 intRet = 1;
			 }
		}
		/*
		if(intForcar == 1)
			intRet = 1;
		*/
		return intRet;
	}
	private Integer existeTipo(List<PscProtEventoRfb> lstPscProtEventoRfb, Integer intTipo) {
		Integer intRet = 0;
		for (Iterator iterator = lstPscProtEventoRfb.iterator(); iterator.hasNext();) {
			PscProtEventoRfb pscProtEventoRfb = (PscProtEventoRfb) iterator.next();
			if (pscProtEventoRfb.getPev_cod_evento() != intTipo)
				return 1;
		}
		return intRet;
	}
	
	public Integer validacaoPrimaria(String strProtocolo) {
		Integer intRetorno = null;
		
		RucGeneral rucGeneral = rucGeneralServico.obtemRucGeneral(strProtocolo);
		List<PscProtEventoRfb> lstPscProtEventoRfb = pscProtEventoRfbServico.obtemPscProtEventoRfb(rucGeneral.getIntIdRucGeneral());
		
		Integer intExisteTipo = existeTipo(lstPscProtEventoRfb, 101);
		if (intExisteTipo == 1)
		{
			Integer intTotal = cadastroGeralServico.obtemTotalCadastros(rucGeneral.getRgecgccpf().trim());
			if (intTotal == 0)
			{
				intRetorno = 1;
				rucGeneral.setIntIdErro(intRetorno);
				rucGeneral.setStrStatusImportacao("N");
				rucGeneralServico.salvarRucGeneral(rucGeneral);
			}
		}
		
		return intRetorno;
	}

	public Response processamentoDados(String strProtocolo, Integer intForcar) {
		//Alterado Retorno int para Response;
		Configuracao configuracao = configuracaoService.obtemConfiguracao();
		Response r = new Response();
		r.setTitulo("processamentoDados");
		r.setTimesatamp(System.currentTimeMillis());
		
		// busca dados
		int intRetorno = 0;
		//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [RucGeneral - ObtemRucGeneral]", "P");
		RucGeneral rucGeneral = rucGeneralServico.obtemRucGeneral(strProtocolo);
		//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [PscProtEventoRfb - ObtemPscProtEventoRfb]", "P");
		List<PscProtEventoRfb> lstPscProtEventoRfb = pscProtEventoRfbServico.obtemPscProtEventoRfb(rucGeneral.getIntIdRucGeneral());
		
		//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [RucEstab - ObtemRucEstab]", "P");
		RucEstab rucEstab = rucEstabServico.obtemRucEstab(rucGeneral.getIntIdRucGeneral());
		// ------------
		
		RucComp rucComp = rucCompServico.obtemRucComp(rucGeneral.getIntIdRucGeneral());

		try {
			// Inclusão de novos cadastros
			// 101 Novo cadastro na cidade o 209 é descrito como alteração, mas é um novo
			// cadastro no sistema, pois a empresa vem de outra cidade do estado
			if ((lstPscProtEventoRfb.get(0).getPev_cod_evento() == 101) || (existeTipo209(lstPscProtEventoRfb, intForcar, rucGeneral.getRgecgccpf().trim()) == 1)) {
				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Novo Cadastro]", "P");
				// Cadastra as pessoas referente a empresa (Empresa e sócios)
				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Obtem Código Pessoa]", "P");
				BigDecimal decIdPessoa = pessoaServico.processaCadastroPessoa(rucGeneral, rucEstab, intForcar, configuracao);

				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Contato Pessoa]", "P");
				contatoPessoaServico.salvarContatoPessoa(rucGeneral.getIntIdRucGeneral());

				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Salva CadastroGeral]", "P");
				CadastroGeral cadastroGeral = cadastroGeralServico.salvarCadastroGeral(rucGeneral, rucEstab, decIdPessoa, configuracao);

				Utilidade.geraArquivo(
						Calendar.getInstance().getTime() + " ProcessamentoDados [Salva CadastroMobiliario] - [" + rucGeneral.getRgepraprotocolo() + "]", "P");
				cadastroMobiliarioServico.salvarCadastroMobiliario(cadastroGeral, rucGeneral, rucEstab.getRes_area(), rucComp);

				Utilidade.geraArquivo(
						Calendar.getInstance().getTime() + " ProcessamentoDados [Salva SituacaoMobiliario] - [" + rucGeneral.getRgepraprotocolo() + "]", "P");
				mobiarioSituacaoServico.salvarMobiliarioSituacao(cadastroGeral.getCadastrogeral(), configuracao.getIntIdSituacaoMobiliario());

				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Salva contrato social]", "P");
				ContratoSocial contratoSocial = new ContratoSocial();
				if (existeTipo209(lstPscProtEventoRfb, intForcar, rucGeneral.getRgecgccpf().trim()) == 1)
					contratoSocial = contratoSocialServico.salvarContratoSocial(
							cadastroGeral.getCadastrogeral(),
							rucGeneral.getIntIdRucGeneral(),
							"");
				else
					contratoSocial = contratoSocialServico.salvarContratoSocial(cadastroGeral.getCadastrogeral(),
							rucGeneral.getIntIdRucGeneral());

				//Utilidade.geraArquivo(
				//		Calendar.getInstance().getTime() + " ProcessamentoDados [Salva contrato social pessoa]", "P");
				contratoSocialPessoaServico.salvarContratoSocialPessoa(rucGeneral.getIntIdRucGeneral(),
						cadastroGeral.getCadastrogeral(),contratoSocial);

				//Utilidade.geraArquivo(
				//		Calendar.getInstance().getTime() + " ProcessamentoDados [Salva Mobiliario Atividade]", "P");
				mobiarioAtividadeServico.salvarMobiliarioAtividade(cadastroGeral.getCadastrogeral(),
						rucGeneral.getIntIdRucGeneral());

				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Salva Mobiliario Cnae]",
				//		"P");
				mobiarioCnaeServico.salvarMobiliarioCnae(cadastroGeral.getCadastrogeral(),
						rucGeneral.getIntIdRucGeneral());

				//Utilidade.geraArquivo(
				//		Calendar.getInstance().getTime() + " ProcessamentoDados [Obtem codigo CadastroGeral]", "P");
				rucGeneral.setDecCadastroGeralAise(cadastroGeral.getCadastrogeral());

				rucGeneral.setDtaGravacao(new Date());
				rucGeneral.setStrStatusImportacao("G");
				rucGeneral.setDecCadastroGeralAise(cadastroGeral.getCadastrogeral());
				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Salva CadastroGeral]", "P");
				rucGeneralServico.salvarRucGeneral(rucGeneral);
				processaAlteracoes(rucGeneral, lstPscProtEventoRfb, rucEstab, intForcar, configuracao);
			} else {
				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Alteracao Cadastro]", "P");
				//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Obtem CadastroGeral]", "P");
				
				//CadastroGeral cadastroGeral = cadastroGeralServico.obtemCadastroGeralUnico(rucGeneral.getRgecgccpf().trim());
				r = cadastroGeralServico.obtemCadastroGeralUnicoResponse(rucGeneral.getRgecgccpf().trim());

				if (r.getStatus() != 404l) {
					//Utilidade.geraArquivo(
					//		Calendar.getInstance().getTime() + " ProcessamentoDados [CadastroGeral Encontrado]", "P");
					//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Obtem Pessoa]", "P");
					Pessoa pessoa = pessoaServico.obtemPessoa(((CadastroGeral)r.getData()).getPessoa());
					
							
							
					for (Iterator iterator = lstPscProtEventoRfb.iterator(); iterator.hasNext();) {
						PscProtEventoRfb pscProtEventoRfb = (PscProtEventoRfb) iterator.next();

						System.out.println("========================");
						System.out.println("=======[ EVENTO ]=======");
						System.out.println("========================");
						System.out.println("=====####" + pscProtEventoRfb.getPev_cod_evento().toString() +  "####=====");
						System.out.println("========================");
						if ((pscProtEventoRfb.getPev_cod_evento() == 202) || (intForcar == 1)) // 202 - Alteração da pessoa física responsável
																			// perante o CNPJ
						{// Aqui ver uma forma de sempre incluir um novo contrato social com as novas
							// informacoes
							//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 202]", "P");
							pessoaServico.processaCadastroPessoa(rucProfServico.obtemRucProf(rucGeneral.getIntIdRucGeneral()), intForcar);
							contratoSocialPessoaServico.alterarContratoSocialPessoa(
									rucGeneral.getIntIdRucGeneral(),
									((CadastroGeral)r.getData()).getCadastrogeral());
						} 
						else if ((pscProtEventoRfb.getPev_cod_evento() == 203) || (intForcar == 1)) // 203 - Exclusão do título do
																				// estabelecimento (nome de fantasia)
						{
							//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 203]", "P");
							pessoa.setStrNomeFantasiaPessoa("");
							pessoaServico.salvarPessoa(pessoa);
						} 
						else if ((pscProtEventoRfb.getPev_cod_evento() == 211)  || (intForcar == 1)) // Alteração de endereço dentro do mesmo
																				// município
						{
							//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 211]", "P");
							RucProf rucProf = rucProfServico.obtemRucProf(rucGeneral.getIntIdRucGeneral(),
									                                      rucGeneral.getRgecgccpf());
							pessoaEnderecoServico.alterarPessoaEndereco(pessoa.getDecPessoa(), rucEstab, configuracao);
							cadastroGeralServico.alteraEnderecoCadastroGeral(rucGeneral.getDecCadastroGeralAise(), rucEstab, configuracao);
						} 
						else if ((pscProtEventoRfb.getPev_cod_evento() == 220) || (intForcar == 1)) // 220 - Alteração do nome empresarial
																				// (firma ou denominação)
						{
							//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 220]", "P");
							pessoa.setStrNomePessoa(rucGeneral.getRgenomb());
							pessoaServico.salvarPessoa(pessoa);
						} 
						else if ((pscProtEventoRfb.getPev_cod_evento() == 225)  || (intForcar == 1)) // 225 - Alteração da natureza jurídica
						{
							//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 225]", "P");
							CadastroMobiliario cadastroMobiliario = cadastroMobiliarioServico
									.obtemCadastroMobiliario(((CadastroGeral)r.getData()).getCadastrogeral());
							rucComp = rucCompServico.obtemRucComp(rucGeneral.getIntIdRucGeneral());
							cadastroMobiliario.setIdnaturezajuridica(new BigDecimal(rucComp.getRco_tnc_cod_natur()));
							cadastroMobiliarioServico.salvarCadastroMobiliario(cadastroMobiliario);
						} 
						else if ((pscProtEventoRfb.getPev_cod_evento() == 244)  || (intForcar == 1)) // 244 - Alteração de atividades
																				// econômicas (principal e secundárias)
						{
							//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 244]", "P");
							mobiarioAtividadeServico.alterarMobiliarioAtividade(((CadastroGeral)r.getData()).getCadastrogeral(),
									rucGeneral.getIntIdRucGeneral());
						} 
						else if ((pscProtEventoRfb.getPev_cod_evento() == 247)  || (intForcar == 1)) // 247 - Alteração de capital social
						{
							//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 247]", "P");
							contratoSocialServico.salvarContratoSocial(((CadastroGeral)r.getData()).getCadastrogeral(),
									rucGeneral.getIntIdRucGeneral());
						}
						else if (pscProtEventoRfb.getPev_cod_evento() == 517 ) // Baixa
						{
							mobiarioSituacaoServico.salvarMobiliarioBaixado(((CadastroGeral)r.getData()).getCadastrogeral(), rucGeneral);
						}
						
					}
					rucGeneral.setDecCadastroGeralAise(((CadastroGeral)r.getData()).getCadastrogeral());
					rucGeneral.setDtaGravacao(new Date());
					rucGeneral.setStrStatusImportacao("G");
					rucGeneral.setDecCadastroGeralAise(((CadastroGeral)r.getData()).getCadastrogeral());
					//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Salva CadastroGeral - Finalizou]","P");
					rucGeneralServico.salvarRucGeneral(rucGeneral);
					r.setStatus(new Long(HttpStatus.OK.value()));
				} /*else {
					rucGeneral.setStrStatusImportacao("N");
					//rucGeneral.setDecCadastroGeralAise(((CadastroGeral)r.getData()).getCadastrogeral());
					//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Salva CadastroGeral - Nao cadastrou]", "P");
					rucGeneralServico.salvarRucGeneral(rucGeneral);
					r.setStatus(new Long(HttpStatus.NOT_MODIFIED.value()));
					intRetorno = 2;
				}*/
			}
			
			String strEventos = "";
			for (int i = 0; i < lstPscProtEventoRfb.size(); i++) {
				strEventos = strEventos.concat(lstPscProtEventoRfb.get(i).getPev_cod_evento().toString().concat(" - ").concat(lstPscProtEventoRfb.get(i).getPev_nome_evento().concat(";\n")) );
			}
			
			
			if (rucGeneral.getDecCadastroGeralAise() != null)
			{
				String strObservacao = "Registro inclusão/alteração [REGIN] "
						.concat("Protocolo: ").concat(strProtocolo).concat("\n")
						.concat("Eventos: ").concat("\n")
						.concat(strEventos);
				ObservacaoCadastro obs = new ObservacaoCadastro();
				obs.setTipocadastro(new BigDecimal("2"));
				obs.setCadastrogeral(rucGeneral.getDecCadastroGeralAise());
				obs.setDescricao(strObservacao);
				obs.setRestritiva("N");
				obs.setUsuario("REGIN");
				obs = observacaoCadastroServico.salvarObservacaoCadastro(obs);				
			}
		} 
		catch (Exception e) {
			r.setStatus(new Long(HttpStatus.NOT_MODIFIED.value()));
			r.setMensagem(e.getMessage());
			System.out.println(e.getMessage());
			intRetorno = 9999;
			return r;
		}
		// }
		r.setMensagem("Registro salvo no Aise com sucesso!");
		r.setStatus(new Long(HttpStatus.OK.value()));
		return r;
	}
	
	private Integer processaAlteracoes(
			RucGeneral rucGeneral, 
			List<PscProtEventoRfb> lstPscProtEventoRfb, 
			RucEstab rucEstab, 
			Integer intForcar, 
			Configuracao configuracao
		) {
		CadastroGeral cadastroGeral = cadastroGeralServico.obtemCadastroGeralUnico(rucGeneral.getRgecgccpf().trim());

		Integer intRetorno = 0;
		if (cadastroGeral != null) {
			//Utilidade.geraArquivo(
			//		Calendar.getInstance().getTime() + " ProcessamentoDados [CadastroGeral Encontrado]", "P");
			//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Obtem Pessoa]", "P");
			Pessoa pessoa = pessoaServico.obtemPessoa(cadastroGeral.getPessoa());

			for (Iterator iterator = lstPscProtEventoRfb.iterator(); iterator.hasNext();) {
				PscProtEventoRfb pscProtEventoRfb = (PscProtEventoRfb) iterator.next();

				//--if (pscProtEventoRfb.getPev_cod_evento() == 202) // 202 - Alteração da pessoa física responsável
				//--													// perante o CNPJ
				//--{// Aqui ver uma forma de sempre incluir um novo contrato social com as novas
				//--	// informacoes
				//--	//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 202]", "P");
				//--	pessoaServico.processaCadastroPessoa(rucProfServico.obtemRucProf(rucGeneral.getIntIdRucGeneral()), intForcar);
				//--	contratoSocialPessoaServico.alterarContratoSocialPessoa(
				//--			rucGeneral.getIntIdRucGeneral(),
				//--			cadastroGeral.getCadastrogeral());
				//--} 
				//--else 
				//--	if (pscProtEventoRfb.getPev_cod_evento() == 203) // 203 - Exclusão do título do
				//--														// estabelecimento (nome de fantasia)
				//--{
				//--	//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 203]", "P");
				//--	pessoa.setStrNomeFantasiaPessoa("");
				//--	pessoaServico.salvarPessoa(pessoa);
				//--} 
				//--else 
					if (pscProtEventoRfb.getPev_cod_evento() == 211) // Alteração de endereço dentro do mesmo
																		// município
				{
					//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 211]", "P");
					RucProf rucProf = rucProfServico.obtemRucProf(rucGeneral.getIntIdRucGeneral(),
							                                      rucGeneral.getRgecgccpf());
					pessoaEnderecoServico.alterarPessoaEndereco(pessoa.getDecPessoa(), rucEstab, configuracao);
				}/* verificar mais tarde 
				else if (pscProtEventoRfb.getPev_cod_evento() == 218) // Alteração de endereço eletronico - e-mail
				{
					
				}*/
				//--else if (pscProtEventoRfb.getPev_cod_evento() == 220) // 220 - Alteração do nome empresarial
				//--														// (firma ou denominação)
				//--{
				//--{	//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 220]", "P");
				//--{	pessoa.setStrNomePessoa(rucGeneral.getRgenomb());
				//--{	pessoaServico.salvarPessoa(pessoa);
				//--{}
				else if (pscProtEventoRfb.getPev_cod_evento() == 221) // Alteração de Nome Fantasia
				{
					pessoa.setStrNomeFantasiaPessoa(rucEstab.getRes_nom_estab());
					pessoaServico.salvarPessoa(pessoa);
				}
				else if (pscProtEventoRfb.getPev_cod_evento() == 225) // 225 - Alteração da natureza jurídica
				{
					//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 225]", "P");
					CadastroMobiliario cadastroMobiliario = cadastroMobiliarioServico
							.obtemCadastroMobiliario(cadastroGeral.getCadastrogeral());
					RucComp rucComp = rucCompServico.obtemRucComp(rucGeneral.getIntIdRucGeneral());
					cadastroMobiliario.setIdnaturezajuridica(new BigDecimal(rucComp.getRco_tnc_cod_natur()));
					cadastroMobiliarioServico.salvarCadastroMobiliario(cadastroMobiliario);
				} 
				//--{else if (pscProtEventoRfb.getPev_cod_evento() == 244) // 244 - Alteração de atividades
				//--{														// econômicas (principal e secundárias)
				//--{{
				//--{	//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 244]", "P");
				//--{	mobiarioAtividadeServico.alterarMobiliarioAtividade(cadastroGeral.getCadastrogeral(),
				//--{			rucGeneral.getIntIdRucGeneral());
				//--{} 
				else if (pscProtEventoRfb.getPev_cod_evento() == 247) // 247 - Alteração de capital social
				{
					//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Processo 247]", "P");
					
					contratoSocialServico.salvarContratoSocialAlteraCaptalSocial(
							cadastroGeral.getCadastrogeral(),
							rucGeneral.getIntIdRucGeneral());
				}
			}
			rucGeneral.setDecCadastroGeralAise(cadastroGeral.getCadastrogeral());
			rucGeneral.setDtaGravacao(new Date());
			rucGeneral.setStrStatusImportacao("G");
			//rucGeneral.setDecCadastroGeralAise(cadastroGeral.getCadastrogeral());
			//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Salva CadastroGeral - Finalizou]","P");
			rucGeneralServico.salvarRucGeneral(rucGeneral);
		} else {
			rucGeneral.setStrStatusImportacao("N");
			//rucGeneral.setDecCadastroGeralAise(cadastroGeral.getCadastrogeral());
			//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Salva CadastroGeral - Nao cadastrou]", "P");
			rucGeneralServico.salvarRucGeneral(rucGeneral);
			intRetorno = 2;
		}
		
		return intRetorno;
	}
}