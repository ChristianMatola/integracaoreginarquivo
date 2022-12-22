package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Configuracao;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucProf;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Bairro;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Cidade;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Logradouro;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.PessoaEndereco;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.PessoaEnderecoRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;


@Service
public class PessoaEnderecoServico {
	@Autowired
	PessoaEnderecoRepositorio enderecoPessoas;
	
	@Autowired
	LogradouroServico logradouroService;
	
	@Autowired
	CidadeServico cidadeService;
	
	@Autowired
	BairroServico bairroService;
	
	public BigDecimal obtemPessoaEnderecoSequencialPessoa(BigDecimal decPessoa)
	{
		return enderecoPessoas.findEnderecosByPessoa(decPessoa);
	}

	public PessoaEndereco obtemPessoaEndereco(BigDecimal decPessoa)
	{
		return enderecoPessoas.getOne(decPessoa);
	}
	
	public PessoaEndereco obtemUltimoEnderecoPessoa(BigDecimal decPessoa) {
		return enderecoPessoas.findByPessoaUltimaSequencia(decPessoa);
	}
	
	public PessoaEndereco salvar(PessoaEndereco pessoaEndereco)
	{
		try {
			pessoaEndereco = enderecoPessoas.save(pessoaEndereco);	
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [Salvar] - " + e.getCause().getMessage(), "E");
		}
		return pessoaEndereco;
	}
	
	public void apagarPessoaEndereco(BigDecimal decPessoa)
	{
		try {
			enderecoPessoas.deleteByPessoa(decPessoa);
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [Apagar] - " + e.getCause().getMessage(), "E");
		}
		
	}
	
	public PessoaEndereco cadastrarPessoaEndereco(BigDecimal decIdPessoa, 
			                                      BigDecimal decIdLogradouro, 
			                                      BigDecimal decIdBairro, 
			                                      RucEstab rucEstab,
			                                      Configuracao configuracao)
	{
		PessoaEndereco pessoaEndereco = new PessoaEndereco();
		
		try {
			pessoaEndereco.setDecPessoa(decIdPessoa);
			pessoaEndereco.setDecSequencia(obtemPessoaEnderecoSequencialPessoa(decIdPessoa).add(new BigDecimal("1")));
			//pessoaEndereco.setDecSequencia(new BigDecimal("1"));
			pessoaEndereco.setStrTipoEndereco("3");
			pessoaEndereco.setStrDomicilioFiscalEstabelecido("S");
			pessoaEndereco.setDecLogradouro(decIdLogradouro);
			pessoaEndereco.setStrNumero(rucEstab.getRes_nume());
			pessoaEndereco.setStrComplemento(rucEstab.getRes_ident_comp());
			pessoaEndereco.setDecBairro(decIdBairro);
			pessoaEndereco.setDecCidade(configuracao.getIntIdCidadeCliente());
			pessoaEndereco.setDecCep(new BigDecimal(rucEstab.getRes_zona_postal().trim()));
			pessoaEndereco.setStrUnidadeFederacao(rucEstab.getRes_tes_cid_estado());

			pessoaEndereco = salvar(pessoaEndereco);
	
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [CadastrarPessoaEndereco #1] - " + e.getCause().getMessage(), "E");
		}
				
		return pessoaEndereco;
	}
	
	public PessoaEndereco cadastrarPessoaEndereco(BigDecimal decIdPessoa, 
            BigDecimal decIdLogradouro, 
            BigDecimal decIdBairro, 
            RucProf rucProf,
            Configuracao configuracao)
	{

		PessoaEndereco pessoaEndereco = new PessoaEndereco();
		
		try {
			pessoaEndereco.setDecPessoa(decIdPessoa);
			pessoaEndereco.setDecSequencia(obtemPessoaEnderecoSequencialPessoa(decIdPessoa).add(new BigDecimal("1")));
			pessoaEndereco.setStrTipoEndereco("3");
			pessoaEndereco.setStrDomicilioFiscalEstabelecido("S");
			pessoaEndereco.setDecLogradouro(decIdLogradouro);
			pessoaEndereco.setStrNumero(rucProf.getRpr_nume());
			pessoaEndereco.setStrComplemento(rucProf.getRpr_ident_comp());
			pessoaEndereco.setDecBairro(decIdBairro);
			pessoaEndereco.setDecCidade(configuracao.getIntIdCidadeCliente());
			pessoaEndereco.setDecCep(new BigDecimal(rucProf.getRpr_zona_postal()));
			pessoaEndereco.setStrUnidadeFederacao(rucProf.getRpr_tes_cod_estado().trim());
			
			pessoaEndereco = salvar(pessoaEndereco);	
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [CadastrarPessoaEndereco #2] - " + e.getCause().getMessage(), "E");
		}
		
		return pessoaEndereco;
	}
	
	public void alterarPessoaEndereco(BigDecimal decIdPessoa, 
						              RucEstab rucEstab,
						              Configuracao configuracao)
	{
		try {
			apagarPessoaEndereco(decIdPessoa);
			
			/*String strCidade = "";
			//Retirar essa porcaria quando for refazer o sistema - vÊ se coloca dinamico isso da proxima vez
			 * Pronto retirei=====
			if (UtilConfiguracao.cliente == 1)
				strCidade = "teresopolis";
			else if (UtilConfiguracao.cliente == 2)
				strCidade = "rio bonito";
			*/
			Cidade cidade = cidadeService.obtemCidadeCadastro(configuracao.getStrNomeCidade().trim().toLowerCase(), configuracao.getIntIdCidadeCliente());
			Logradouro logradouro = logradouroService.cadastrarLogradouro(rucEstab.getRes_ttl_tip_logradouro(), rucEstab.getRes_direccion(), configuracao);
			Bairro bairro = bairroService.cadastrarBairro(rucEstab.getRes_urbanizacion(), configuracao.getIntIdCidadeCliente());
			
			cadastrarPessoaEndereco(decIdPessoa, 
			                        logradouro.getDecLogradouro(), 
			                        bairro.getDecBairro(), 
			                        rucEstab,
			                        configuracao);	
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [AlterarPessoaEndereco #2] - " + e.getCause().getMessage(), "E");
		}
		
	}
}
