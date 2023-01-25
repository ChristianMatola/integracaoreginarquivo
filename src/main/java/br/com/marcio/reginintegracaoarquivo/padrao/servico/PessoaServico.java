package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Configuracao;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucProf;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Bairro;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Cidade;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Logradouro;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Pessoa;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.PessoaEndereco;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.PessoaRepositorio;


@Service
public class PessoaServico {
	
	@Autowired 
	PessoaRepositorio pessoaRepositorio;
	
	@Autowired
	CidadeServico cidadeService;
	
	@Autowired
	LogradouroServico logradouroServico;
	
	@Autowired
	BairroServico bairroServico;
	
	@Autowired
	PessoaEnderecoServico pessoaEnderecoServico;
	
	@Autowired
	RucProfServico rucProfServico;
	
	@Autowired
	ConfiguracaoServico configuracaoService;
	
	public List<Pessoa> obtemPessoa(String strCpf)
	{
		List<Pessoa> x = pessoaRepositorio.findByStrCnpjCpf(strCpf.trim());
		System.out.println(x.size());
		
		return pessoaRepositorio.findByStrCnpjCpf(strCpf);
	}
	
	public Integer obtemSequenciaPessoa()
	{
		return pessoaRepositorio.findPessoaBySequencial();
	}
	
	public Pessoa obtemPessoa(BigDecimal decPessoa)
	{
		return pessoaRepositorio.findPessoaCodigo(decPessoa);
	}
	
	public BigDecimal obtemUltimaPessoa()
	{
		return pessoaRepositorio.findPessoaMaximo();
	}
	
	public Pessoa obtemPessoaCadastrogeral(BigDecimal decPessoa) {
		return pessoaRepositorio.findPessoaByCadastrogeral(decPessoa);
	}
	
	public Pessoa salvarPessoa(Pessoa pessoa)
	{
		try {
			pessoa = pessoaRepositorio.save(pessoa);
		} catch (Exception e) {
			//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " Pessoa [SalvarPessoa] - " + e.getCause().getMessage(), "E");
		}
		
		return pessoa;
	}
	
	protected Integer verificaPessoaExiste(String strCnpjCpf, Integer intForcar)
	{
		String strMensagem = "";
		Integer intRet = 0;
		List<Pessoa> pExiste = pessoaRepositorio.findCPFCNPJ(strCnpjCpf.trim());
		
		if (pExiste.size() > 0)
		{   //Achou a pessoa e obtem seu código
			intRet = Integer.parseInt(pExiste.get(0).getDecPessoa().toString());
			strMensagem = "Pessoa ja cadastrada";
			System.out.println("Aviso: " + strMensagem);
		}
		else
		{
			intRet = 0;
		}
		//Comentado pra teste
		/*if(intForcar == 1)
			intRet = 0;
			*/
		return intRet;
	}
	public BigDecimal processaCadastroPessoa(RucGeneral rucGeneral, RucEstab rucEstab, Integer intForcar, Configuracao configuracao)
	{
		Integer intIdPessoaVer = 0;
		Pessoa pessoa = new Pessoa();
		Logradouro logradouro = new Logradouro();
		Bairro bairro = new Bairro();

		/*Verifica se ja existe no cadastro de pessoas*/
		//CadastraPessoa Empresa
		intIdPessoaVer = verificaPessoaExiste(rucGeneral.getRgecgccpf().trim(), intForcar);
		//intIdPessoaVer > 0 ---- Pessoa Ja existe
		if (intIdPessoaVer == 0)
		{		
			BigDecimal codigoPessoa = null;
			//Verifica se ja tem cadastro no Aise - TribCadastroGeral
			if ((intForcar == 1) & (rucGeneral.getDecCadastroGeralAise() != null)) {
				//codigoPessoa = obtemPessoaCadastrogeral(rucGeneral.getDecCadastroGeralAise()).getDecPessoa();
				/*Pesquisa pessoa no cadastro geral. Uma pessoa ja associada a um cadastro de empresa.*/
				pessoa = obtemPessoaCadastrogeral(rucGeneral.getDecCadastroGeralAise());

				if (pessoa  == null) {
					codigoPessoa = new BigDecimal(obtemSequenciaPessoa().toString());
					pessoa = new Pessoa();
				}
			}
			else
			{
				codigoPessoa = new BigDecimal(obtemSequenciaPessoa().toString());
			}
			intIdPessoaVer = 0; //obtemSequenciaPessoa();
			pessoa.setDecPessoa(codigoPessoa);
			pessoa.setStrTipoPessoa((rucGeneral.getRge_tge_vtip_pers()==1 ? "F" : "J"));
			pessoa.setStrNomePessoa(rucGeneral.getRgenomb());
			pessoa.setStrNomeFantasiaPessoa(rucEstab.getRes_nom_estab());
			pessoa.setStrCnpjCpf(rucGeneral.getRgecgccpf().trim());
			pessoa.setStrUsuarioInclusao("REGIN");
			pessoa.setStrInativo("N");
			pessoa.setStrContribuinte("S");	
			pessoa = salvarPessoa(pessoa);
			
			bairro = bairroServico.cadastrarBairro(rucEstab.getRes_urbanizacion(), configuracao.getIntIdCidadeCliente());
			logradouro = logradouroServico.cadastrarLogradouro(rucEstab.getRes_ttl_tip_logradouro(), rucEstab.getRes_direccion(), configuracao);
			PessoaEndereco pessoaEndereco = pessoaEnderecoServico.cadastrarPessoaEndereco(pessoa.getDecPessoa(), logradouro.getDecLogradouro(), bairro.getDecBairro(), rucEstab, configuracao);
			
			processaCadastroPessoa(rucProfServico.obtemRucProf(rucGeneral.getIntIdRucGeneral()), intForcar);
			intIdPessoaVer = pessoa.getDecPessoa().intValueExact();
		}
		else
		{
			bairro = bairroServico.cadastrarBairro(rucEstab.getRes_urbanizacion(), configuracao.getIntIdCidadeCliente());
			logradouro = logradouroServico.cadastrarLogradouro(rucEstab.getRes_ttl_tip_logradouro(), rucEstab.getRes_direccion(), configuracao);
			PessoaEndereco pessoaEndereco = pessoaEnderecoServico.cadastrarPessoaEndereco(new BigDecimal(intIdPessoaVer.toString()), logradouro.getDecLogradouro(), bairro.getDecBairro(), rucEstab, configuracao);
			
			//processaCadastroPessoa(rucProfServico.obtemRucProf(rucGeneral.getIntIdRucGeneral()), intForcar);
			//intIdPessoaVer = pessoa.getDecPessoa().intValueExact();
			processaCadastroPessoa(rucProfServico.obtemRucProf(rucGeneral.getIntIdRucGeneral()), intForcar);
		}
		
		return new BigDecimal(intIdPessoaVer);
	}
	
	public void processaCadastroPessoa(List<RucProf> lstRucProf, Integer intForcar)
	{
		                    
		Pessoa pessoa = null;
		Cidade cidade = null;
		Bairro bairro = new Bairro();
		Configuracao configuracao = configuracaoService.obtemConfiguracao();
		for (int i = 0; i < lstRucProf.size(); i++) 
		{
			Integer intRet = verificaPessoaExiste(lstRucProf.get(i).getRpr_cgc_cpf_secd(), intForcar);
			if (intRet == 0)
			{
				Pessoa socio = new Pessoa();
				PessoaEndereco pessoaEndereco = new PessoaEndereco();
				
				socio.setDecPessoa(new BigDecimal(pessoaRepositorio.findPessoaBySequencial().toString()));
				socio.setStrTipoPessoa((lstRucProf.get(i).getRpr_cgc_cpf_secd().trim().length() < 14 ? "F" : "J"));
				socio.setStrNomePessoa(lstRucProf.get(i).getRpr_nomb());
				socio.setStrCnpjCpf(lstRucProf.get(i).getRpr_cgc_cpf_secd().trim());
				socio.setStrInativo("N");
				socio.setStrUsuarioInclusao("REGIN");
				socio.setStrContribuinte("S");
				salvarPessoa(socio);
					
				Logradouro logradouro = new Logradouro();
				cidade = new Cidade();
				int intCidade = lstRucProf.get(i).getRpr_desc_municipio().toString().length();
				if (intCidade != 0)
				{
					cidade = cidadeService.obtemCidadeCadastro(lstRucProf.get(i).getRpr_desc_municipio(), configuracao.getIntIdCidadeCliente());
					logradouro = logradouroServico.cadastrarLogradouro(lstRucProf.get(i).getRpr_ttl_tip_logradouro(), lstRucProf.get(i).getRpr_direccion(), configuracao);
					bairro = bairroServico.cadastrarBairro(lstRucProf.get(i).getRpr_urbanizacion(), configuracao.getIntIdCidadeCliente());
					
					pessoaEndereco = pessoaEnderecoServico.cadastrarPessoaEndereco(socio.getDecPessoa(), 
							                                                       logradouro.getDecLogradouro(), 
							                                                       bairro.getDecBairro(), 
							                                                       lstRucProf.get(i), configuracao);
				}
				else
				{
					if ((logradouro.getDecLogradouro() != null) || (bairro.getDecBairro() != null)) {
						pessoaEndereco = pessoaEnderecoServico.cadastrarPessoaEndereco(socio.getDecPessoa(), 
	                            logradouro.getDecLogradouro(), 
	                            bairro.getDecBairro(), 
	                            lstRucProf.get(i), configuracao);
					}
				}
			}
		}
		
	}	
}
