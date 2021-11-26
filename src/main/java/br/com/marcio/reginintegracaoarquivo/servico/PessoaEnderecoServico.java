package br.com.marcio.reginintegracaoarquivo.servico;

import java.math.BigDecimal;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.modelo.RucProf;
import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Bairro;
import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Cidade;
import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Logradouro;
import br.com.marcio.reginintegracaoarquivo.modelo.elotech.PessoaEndereco;
import br.com.marcio.reginintegracaoarquivo.repositorio.PessoaEnderecoRepositorio;
import br.com.marcio.reginintegracaoarquivo.util.Utilidade;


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
			enderecoPessoas.deleteById(decPessoa);
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [Apagar] - " + e.getCause().getMessage(), "E");
		}
		
	}
	
	public PessoaEndereco cadastrarPessoaEndereco(BigDecimal decIdPessoa, 
			                                      BigDecimal decIdLogradouro, 
			                                      BigDecimal decIdBairro, 
			                                      RucEstab rucEstab)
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
			pessoaEndereco.setDecCidade(new BigDecimal("7102"));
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
            RucProf rucProf)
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
			pessoaEndereco.setDecCidade(new BigDecimal("7102"));
			pessoaEndereco.setDecCep(new BigDecimal(rucProf.getRpr_zona_postal()));
			pessoaEndereco.setStrUnidadeFederacao(rucProf.getRpr_tes_cod_estado().trim());
			
			pessoaEndereco = salvar(pessoaEndereco);	
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [CadastrarPessoaEndereco #2] - " + e.getCause().getMessage(), "E");
		}
		
		return pessoaEndereco;
	}
	
	public void alterarPessoaEndereco(BigDecimal decIdPessoa, 
						            RucEstab rucEstab)
	{
		try {
			apagarPessoaEndereco(decIdPessoa);
			
			Cidade cidade = cidadeService.obtemCidadeCadastro("teresopolis");
			Logradouro logradouro = logradouroService.cadastrarLogradouro(rucEstab.getRes_ttl_tip_logradouro(), rucEstab.getRes_direccion());
			Bairro bairro = bairroService.cadastrarBairro(rucEstab.getRes_direccion());
			
			cadastrarPessoaEndereco(decIdPessoa, 
			                        logradouro.getDecLogradouro(), 
			                        bairro.getDecBairro(), 
			                        rucEstab);	
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [AlterarPessoaEndereco #2] - " + e.getCause().getMessage(), "E");
		}
		
	}
}
