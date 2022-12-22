package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Configuracao;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto.CadastroAlvaraWebDto;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Bairro;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.CadastroGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Cidade;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Documento;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Logradouro;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Pessoa;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.PessoaEndereco;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.CadastroGeralRepositorio;
//import br.com.marcio.reginintegracaoarquivo.padrao.util.UtilConfiguracao;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;



@Service
public class CadastroGeralServico {
	
	@Autowired
	CadastroGeralRepositorio cadastroGeralRepositorio;
	
	@Autowired
	PessoaServico pessoaService;
	
	@Autowired
	PessoaEnderecoServico pessoaEnderecoServico;
	
	@Autowired
	LogradouroServico logradouroServico;
	
	@Autowired
	BairroServico bairroServico;
	
	@Autowired
	DocumentoServico documentoServico;
	
	@Autowired
	LogradouroServico logradouroService;
	
	@Autowired
	CidadeServico cidadeService;
	
	@Autowired
	BairroServico bairroService;
	
	
	public CadastroGeral obtemCadastroGeralImobiliario(BigDecimal decCadastroGeral)
	{
		return cadastroGeralRepositorio.findCadastroGeralImobiliarioCodigo(decCadastroGeral);
	}
	
	public CadastroGeral obtemCadastroGeral(BigDecimal decCadastroGeral)
	{
		return cadastroGeralRepositorio.findCadastroGeralMobiliario(decCadastroGeral);
	}
	
	public CadastroGeral obtemCadastroGeralCodigo(BigDecimal decCadastroGeral)
	{
		return cadastroGeralRepositorio.findCadastroGeralImobiliarioCodigo(decCadastroGeral);
	}
	public CadastroAlvaraWebDto obtemCadastroGeralCodigoAlvara(BigDecimal decCadastroGeral)
	{
		CadastroGeral c =  cadastroGeralRepositorio.obtemCadastroGeralAlvaraCodigo(decCadastroGeral);
		CadastroAlvaraWebDto cweb = new CadastroAlvaraWebDto();
		if (c != null) {
			cweb.setIntIdEmpresa(c.getCadastrogeral());
			Pessoa p = pessoaService.obtemPessoaCadastrogeral(c.getCadastrogeral());
			cweb.setStrNomeEmpresa(p.getStrNomePessoa());
			cweb.setStrCnpjCpf(p.getStrCnpjCpf());
			cweb.setStrSituacao("Em Atividade");
			Documento d = documentoServico.obtemDocumentoCodigo(decCadastroGeral);
			cweb.setStrCodigoAutenticacao(d.getCodigovalidacao());
		}
		else {
			cweb = null;
		}
		return cweb;
	}
	public List<CadastroAlvaraWebDto> obtemCadastroGeralCnpjAlvara(String strCnpj)
	{
	    List<CadastroGeral>	c = cadastroGeralRepositorio.obtemCadastroGeralAlvaraCnpj(strCnpj);
		List<CadastroAlvaraWebDto> lstCweb = new ArrayList<>();
		for (int i = 0; i < c.size(); i++) {
			CadastroAlvaraWebDto cweb = new CadastroAlvaraWebDto();
			cweb.setIntIdEmpresa(c.get(i).getCadastrogeral());
			Pessoa p = pessoaService.obtemPessoaCadastrogeral(c.get(i).getCadastrogeral());
			cweb.setStrNomeEmpresa(p.getStrNomePessoa());
			cweb.setStrCnpjCpf(p.getStrCnpjCpf());
			cweb.setStrSituacao("Em Atividade");
			Documento d = documentoServico.obtemDocumentoCodigo(c.get(i).getCadastrogeral());
			cweb.setStrCodigoAutenticacao(d.getCodigovalidacao());
			lstCweb.add(cweb);
		}
		
		if (lstCweb.size() == 0)
			lstCweb = null;
		
		return lstCweb ;
 
	}
	public List<CadastroAlvaraWebDto> obtemCadastroGeralAutenticacaoAlvara(String strAutenticacao)
	{
	    List<CadastroGeral>	c = cadastroGeralRepositorio.obtemCadastroGeralAlvaraAutenticacao(strAutenticacao);
		List<CadastroAlvaraWebDto> lstCweb = new ArrayList<>();
		for (int i = 0; i < c.size(); i++) {
			CadastroAlvaraWebDto cweb = new CadastroAlvaraWebDto();
			cweb.setIntIdEmpresa(c.get(i).getCadastrogeral());
			Pessoa p = pessoaService.obtemPessoaCadastrogeral(c.get(i).getCadastrogeral());
			cweb.setStrNomeEmpresa(p.getStrNomePessoa());
			cweb.setStrCnpjCpf(p.getStrCnpjCpf());
			cweb.setStrSituacao("Em Atividade");
			Documento d = documentoServico.obtemDocumentoCodigo(c.get(i).getCadastrogeral());
			cweb.setStrCodigoAutenticacao(d.getCodigovalidacao());
			lstCweb.add(cweb);
		}
		
		if (lstCweb.size() == 0)
			lstCweb = null;
		
		return lstCweb ;
 
	}
		
	public CadastroGeral obtemCadastroGeralUnico(String strCnpj)
	{	
		CadastroGeral cadastroGeral = null;
		List<CadastroGeral> lstCadastroGeral = cadastroGeralRepositorio.findCadastroGeralUnicoLista(strCnpj.trim());
		/*if(lstCadastroGeral.size() > 1) {
			throw new RucGeneralVariosResultadosException("Existem várias empresas com o mesmo CNPJ/CPF com situação ativa, verifique!");
			
		}
		else if(lstCadastroGeral.size() == 0) {
			//if (lstCadastroGeral ) {
				cadastroGeral = new CadastroGeral();
				cadastroGeral.setCadastrogeral(new BigDecimal("0"));
			//}
		}*/
		
		if(lstCadastroGeral.size() > 0)
			cadastroGeral = lstCadastroGeral.get(0);
		else {
			cadastroGeral = new CadastroGeral();
			cadastroGeral.setCadastrogeral(new BigDecimal("0"));
		}
		
		return cadastroGeral;
	}
	
	public Response obtemCadastroGeralUnicoResponse(String strCnpj)
	{	
		Response r = new Response();
		r.setTitulo("obtemCadastroGeralUnicoResponse - CadastrogeralServico");
		r.setTimesatamp(System.currentTimeMillis());
		
		CadastroGeral cadastroGeral = null;
		List<CadastroGeral> lstCadastroGeral = cadastroGeralRepositorio.findCadastroGeralUnicoLista(strCnpj.trim());
		/*if(lstCadastroGeral.size() > 1) {
			throw new RucGeneralVariosResultadosException("Existem várias empresas com o mesmo CNPJ/CPF com situação ativa, verifique!");
			
		}
		else if(lstCadastroGeral.size() == 0) {
			//if (lstCadastroGeral ) {
				cadastroGeral = new CadastroGeral();
				cadastroGeral.setCadastrogeral(new BigDecimal("0"));
			//}
		}*/
		
		if(lstCadastroGeral.size() > 0) {
			r.setData(lstCadastroGeral.get(0));
			r.setStatus(new Long(HttpStatus.OK.value()));
		}
		else {
			r.setData(null);
			r.setMensagem("Empresa com situação 'BAIXADA' ou não existente.");
			r.setStatus(new Long(HttpStatus.NOT_FOUND.value()));
		}
		
		return r;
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
	public CadastroGeral salvarCadastroGeral(RucGeneral rucGeneral, RucEstab rucEstab, BigDecimal decIdPessoa, Configuracao configuracao)
	{
		PessoaEndereco pessoaEnderecoEmpresa = new PessoaEndereco();
		CadastroGeral cadastroGeral = new CadastroGeral();
		if (verificaExisteCadastrogeral(decIdPessoa.precision(), rucGeneral.getRgecgccpf().trim()) == 0)
		{
			//RucComp rucComp = rucCompService.obtemRucComp(rucGeneral.getRgePraProtocolo());

			pessoaEnderecoEmpresa = pessoaEnderecoServico.obtemUltimoEnderecoPessoa(decIdPessoa); 
			
			Bairro bairro     = bairroServico.cadastrarBairro(rucEstab.getRes_urbanizacion(), configuracao.getIntIdCidadeCliente());
			Logradouro logradouro = logradouroServico.cadastrarLogradouro(rucEstab.getRes_ttl_tip_logradouro(), rucEstab.getRes_direccion(), configuracao);
			
			cadastroGeral = new CadastroGeral( 
										new BigDecimal(obtemCadastroGeralSequence()), 
										decIdPessoa,  //pessoa.getDecPessoa() 
					                    "N", 
					                    logradouro.getDecLogradouro(), 
					                    rucEstab.getRes_nume(), 
					                    "N", 
					                     rucEstab.getRes_ident_comp(), 
					                    "N",
					                    configuracao.getIntIdCidadeCliente(), 
					                    bairro.getDecBairro(), 
					                    "N",  
					                    "N", 
					                    "N", 
					                    "N", 
					                    new Date(), new Date(), 
					                    "REGIN", 
					                    new BigDecimal(rucEstab.getRes_zona_postal().trim()),
					                    "N", 
					                    new BigDecimal(obtemCadastroGeralSequence().toString()),
					                    null, //-- pessoaEnderecoEmpresa.getDecSequencia(),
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
	
	public void alteraEnderecoCadastroGeral(
			BigDecimal decIdCadastro, 
            RucEstab rucEstab,
            Configuracao configuracao) {
		try {
			/*String strCidade = "";
			if (UtilConfiguracao.cliente == 1)
				strCidade = "teresopolis";
			else if (UtilConfiguracao.cliente == 2)
				strCidade = "rio bonito";
			*/
			
			Cidade cidade = cidadeService.obtemCidadeCadastro(configuracao.getStrNomeCidade().trim().toLowerCase(), configuracao.getIntIdCidadeCliente());
			Logradouro logradouro = logradouroService.cadastrarLogradouro(rucEstab.getRes_ttl_tip_logradouro(), rucEstab.getRes_direccion(), configuracao);
			Bairro bairro = bairroService.cadastrarBairro(rucEstab.getRes_urbanizacion(), configuracao.getIntIdCidadeCliente());
			
			String strx = decIdCadastro.toString();
			CadastroGeral g = obtemCadastroGeral(decIdCadastro);
			g.setLogradouro(logradouro.getDecLogradouro());
			g.setNumero(rucEstab.getRes_nume());
			g.setComplemento(rucEstab.getRes_ident_comp());
			g.setBairro(bairro.getDecBairro());
			g.setCidade(cidade.getDecCidade());
			g.setCep(new BigDecimal(rucEstab.getRes_zona_postal().trim()));
			g.setUfcorrespondencia(rucEstab.getRes_tes_cid_estado());
			salvarCadastroGeral(g);
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " PessoaEndereco [AlterarPessoaEndereco #2] - " + e.getCause().getMessage(), "E");
		}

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
	public void geraRelatorio(HttpServletResponse response, DataSource dataSource, Integer id)
			throws JRException, SQLException, IOException {
		String strRelatorio = utilConfiguracao.getCaminhoRelatorio();
		
		Map<String, Object> params = new HashMap<>();
		strRelatorio += "\\alvara.jasper";
		params.put("pCadastroGeral", new BigDecimal(id));
		
		JasperPrint jasperPrint = JasperFillManager.fillReport(strRelatorio, params, dataSource.getConnection());

		response.setContentType("application/x-pdf");
		response.setHeader("Content-disposition", "inline; filename=App_report.pdf");

		final OutputStream outStream = response.getOutputStream();
		
		JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
	}
*/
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
