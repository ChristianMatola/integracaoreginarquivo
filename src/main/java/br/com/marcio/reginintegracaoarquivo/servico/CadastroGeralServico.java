package br.com.marcio.reginintegracaoarquivo.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.modelo.elotech.CadastroGeral;
import br.com.marcio.reginintegracaoarquivo.modelo.elotech.PessoaEndereco;
import br.com.marcio.reginintegracaoarquivo.repositorio.CadastroGeralRepositorio;
import br.com.marcio.reginintegracaoarquivo.util.Utilidade;



@Service
public class CadastroGeralServico {
	
	@Autowired
	CadastroGeralRepositorio cadastroGeralRepositorio;
	
	@Autowired
	PessoaServico pessoaService;
	
	@Autowired
	PessoaEnderecoServico pessoaEnderecoServico;
	
	public CadastroGeral obtemCadastroGeral(BigDecimal decCadastroGeral)
	{
		return cadastroGeralRepositorio.findCadastroGeralImobiliarioCodigo(decCadastroGeral);
	}
	public CadastroGeral obtemCadastroGeralCodigo(BigDecimal decCadastroGeral)
	{
		return cadastroGeralRepositorio.findCadastroGeralImobiliarioCodigo(decCadastroGeral);
	}
	public CadastroGeral obtemCadastroGeralUnico(String strCnpj)
	{	
		CadastroGeral cadastroGeral = cadastroGeralRepositorio.findCadastroGeralUnico(strCnpj.trim());
		if (cadastroGeral == null) {
			cadastroGeral = new CadastroGeral();
			cadastroGeral.setCadastrogeral(new BigDecimal("0"));
		}
		
		return cadastroGeral;
	}
	public CadastroGeral salvarCadastroGeral(CadastroGeral cadastroGeral)
	{
		try {
			cadastroGeral = cadastroGeralRepositorio.save(cadastroGeral); 
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " CadastroGeral [SalvarCadastroGeral] - " + e.getCause().getMessage(), "E");
		}
		return cadastroGeral;
	}
	public Integer obtemCadastroGeralSequence()
	{
		return cadastroGeralRepositorio.findCadastroGeraisBySequencial();
	}
	public Integer verificaExisteCadastrogeral(Integer intIdPessoa, String strCnpj)
	{
		String strMensagem = "";
		Integer intRet = 0;
		Integer pExiste = obtemTotalCadastros(strCnpj.trim());
		
		if (pExiste > 0)
		{
			intRet = Integer.parseInt(pExiste.toString());
			strMensagem = "CadastroGeral ja cadastrada";
			System.out.println("Erro: " + strMensagem);
		}
		else
		{
			intRet = 0;
		}
		
		return intRet;
	}
	public CadastroGeral salvarCadastroGeral(RucGeneral rucGeneral, RucEstab rucEstab, BigDecimal decIdPessoa)
	{
		PessoaEndereco pessoaEnderecoEmpresa = new PessoaEndereco();
		CadastroGeral cadastroGeral = new CadastroGeral();
		if (verificaExisteCadastrogeral(decIdPessoa.precision(), rucGeneral.getRgecgccpf().trim()) == 0)
		{
			//RucComp rucComp = rucCompService.obtemRucComp(rucGeneral.getRgePraProtocolo());

			pessoaEnderecoEmpresa = pessoaEnderecoServico.obtemUltimoEnderecoPessoa(decIdPessoa); 
			cadastroGeral = new CadastroGeral( 
										new BigDecimal(obtemCadastroGeralSequence()), 
										decIdPessoa,  //pessoa.getDecPessoa() 
					                    "N", 
					                    pessoaEnderecoEmpresa.getDecLogradouro(), 
					                    rucEstab.getRes_nume(), 
					                    "N", 
					                    rucEstab.getRes_ident_comp(), 
					                    "N",
					                    new BigDecimal("7102"), 
					                    pessoaEnderecoEmpresa.getDecBairro(), 
					                    "N",  
					                    "N", 
					                    "N", 
					                    "N", 
					                    new Date(), new Date(), 
					                    "REGIN", 
					                    new BigDecimal(rucEstab.getRes_zona_postal().trim()),
					                    "N", 
					                    new BigDecimal(obtemCadastroGeralSequence().toString()),
					                    pessoaEnderecoEmpresa.getDecSequencia(),
					                    new BigDecimal(cadastroGeralRepositorio.findCadastroGeraisSeqIdkey().toString()));
			try {
				salvarCadastroGeral(cadastroGeral);
				cadastroGeral = cadastroGeralRepositorio.findByCadastroGeral(cadastroGeral.getCadastrogeral());	
			} catch (Exception e) {
				Utilidade.geraArquivo(e.getMessage(), "E");
				System.out.println(e.getMessage());
			}
			
		}
		else
		{
			cadastroGeral = cadastroGeralRepositorio.findCadastroGeralCnpj(rucGeneral.getRgecgccpf().trim());// obtemCadastroGeral(rucGeneral.getRge_cgc_cpf().trim());
		}
		return cadastroGeral;
	}
	
	public Integer obtemTotalCadastros(String strCnpj)
	{
		return cadastroGeralRepositorio.findTotalCadastro(strCnpj.trim());
	}
	
	public CadastroGeral obtemCadastroGeral(String strMatricula)
	{
		return cadastroGeralRepositorio.findCadastroGeralImobiliarioMatricula(strMatricula);
	}
	
	public CadastroGeral obtemCadastroGeralCNPJ(String strCnpj)
	{
		return cadastroGeralRepositorio.findCadastroGeralCnpj(strCnpj.trim());
	}
	/*
	 * 
	public CadastroGeral obtemCadastroGeral(Parametro parametro)
	{
		try {
			if (parametro.getTipoSelecao().equals("matricula"))
				return obtemCadastroGeral(parametro.getMatricula());
			else if (parametro.getTipoSelecao().equals("codigo"))
				return obtemCadastroGeral(new BigDecimal(parametro.getCodigo()));	
		} catch (EmptyResultDataAccessException e) {
			throw new CadastroGeralNaoEncontradoException("Cadastro não encontrado.");
		}
		
		return null;
	}
	*/
	
}
