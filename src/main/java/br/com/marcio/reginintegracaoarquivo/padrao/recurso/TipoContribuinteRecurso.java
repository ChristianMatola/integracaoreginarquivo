package br.com.marcio.reginintegracaoarquivo.padrao.recurso;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TipoContribuinte;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto.CadastroAlvaraWebDto;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.CadastroGeralServico;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.TipoContribuinteServico;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import net.sf.jasperreports.engine.JRException;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value="api/reginimportacaoarquivo/tipocontribuinte")
public class TipoContribuinteRecurso {
	
	@Autowired
	TipoContribuinteServico tipoContribuinteServico;  

	@Autowired
	DataSource dataSource;

	
	@GetMapping("/obtemtipocontribuintetodos")
	public ResponseEntity<Response> obtemTipoContribuinteTodos(){
		Response response = new Response();
		List<TipoContribuinte> lstTipoContribuinte = tipoContribuinteServico.obtemTipoContribuinte();
		
		if(lstTipoContribuinte.size() > 0) {
			response.setData(lstTipoContribuinte);
			response.setStatus(200l);
			response.setTitulo("TIPO DE CONTRIBUINTES - TODOS");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/obtemtipocontribuinteunico/{codigo}")
	public ResponseEntity<Response> obtemTipoContribuinteUnico(
			@PathVariable("codigo") Integer codigo
			){
		Response response = new Response();
		TipoContribuinte tipoContribuinte = tipoContribuinteServico.obtemTipoContribuinte(codigo);
		
		if(tipoContribuinte != null) {
			response.setData(tipoContribuinte);
			response.setStatus(200l);
			response.setTitulo("TIPO DE CONTRIBUINTES - UNICO");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@PostMapping("/cadastratipocontribuinte")
	public ResponseEntity<Response> salvaTipoContribuinte(
			@Valid @RequestBody TipoContribuinte tipoContribuinte){
		Response response = new Response();
		tipoContribuinte = tipoContribuinteServico.salvaTipoContribuinte(tipoContribuinte);
		
		if(tipoContribuinte != null) {
			response.setData(tipoContribuinte);
			response.setStatus(200l);
			response.setTitulo("TIPO DE CONTRIBUINTES - SALVA");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	
	
	

	
	
	
	
	@Autowired
	CadastroGeralServico cgs;	
	@GetMapping(value = "/cadid/{id}")
	public ResponseEntity<Response> salvarCadastroId(@PathVariable("id") Integer intIdCodigo){
		Response r = new Response<>();
		
		List<CadastroAlvaraWebDto> lstC = new ArrayList<>();
		
		CadastroAlvaraWebDto c = cgs.obtemCadastroGeralCodigoAlvara(new BigDecimal(intIdCodigo));
		r.setTimesatamp(System.currentTimeMillis());
		r.setTitulo("AlvaraWeb - Pesquisa empresa por código");
		if (c == null) {
			r.setData(null);
			r.setStatus(404l); //'NOT FOUND'
			r.setMensagem("Cadastro não encontrado ou não esta liberado a impressão do alvará!");
		}
		else {
			lstC.add(c);
			r.setData(lstC);
			r.setStatus(302l); //'FOUND'
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(r);
	}
	@GetMapping(value = "/caddoc/{cnpjcpf}")
	public ResponseEntity<Response> salvarCadastroCnpjCpf(@PathVariable("cnpjcpf") String strCnojCpf){
		Response r = new Response<>();
		
		List<CadastroAlvaraWebDto> lstC = new ArrayList<>();
		lstC = cgs.obtemCadastroGeralCnpjAlvara(strCnojCpf);
		
		r.setTimesatamp(System.currentTimeMillis());
		r.setTitulo("AlvaraWeb - Pesquisa empresa por cpf/cnpj");
		if (lstC == null) {
			r.setData(null);
			r.setStatus(404l); //'NOT FOUND'
			r.setMensagem("Cadastro não encontrado ou não esta liberado a impressão do alvará!");
		}
		else {
			r.setData(lstC);
			r.setStatus(302l); //'FOUND'
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(r);
	}
	@GetMapping(value = "/cadaut/{autenticacao}")
	public ResponseEntity<Response> salvarCadastroAutenticacao(@PathVariable("autenticacao") String strAutenticacao){
		Response r = new Response<>();
		
		List<CadastroAlvaraWebDto> lstC = new ArrayList<>();
		lstC = cgs.obtemCadastroGeralAutenticacaoAlvara(strAutenticacao);
		
		r.setTimesatamp(System.currentTimeMillis());
		r.setTitulo("AlvaraWeb - Pesquisa empresa por código autenticador");
		if (lstC == null) {
			r.setData(null);
			r.setStatus(404l); //'NOT FOUND'
			r.setMensagem("Cadastro não encontrado ou não esta liberado a impressão do alvará!");
		}
		else {
			r.setData(lstC);
			r.setStatus(302l); //'FOUND'
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(r);
	}
	
	/*
	@GetMapping("/imprimir/{id}")
	public void printReport(
			HttpServletResponse response, 
			@PathVariable(value = "id") Integer id) throws JRException, IOException, SQLException
	{
	    cgs.geraRelatorio(response, dataSource, id);
	}
*/
	
}
