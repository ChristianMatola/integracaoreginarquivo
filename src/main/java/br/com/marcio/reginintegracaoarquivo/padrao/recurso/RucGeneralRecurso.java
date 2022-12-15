package br.com.marcio.reginintegracaoarquivo.padrao.recurso;

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto.PesquisaGeralDto;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto.ReginCadastroCompletoDto;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.ReginCadastroCompletoServico;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.RucGeneralServico;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;

@RestController 
@CrossOrigin(origins = "*")
@RequestMapping(value="api/reginimportacaoarquivo/rucgeneral")
public class RucGeneralRecurso {
	
	@Autowired
	RucGeneralServico rucGeneralServico;
	
	@Autowired
	ReginCadastroCompletoServico cadastroCompletoServico;
	
	@GetMapping("/obtemrucgeneraltodos")
	public ResponseEntity<Response> obtemRucGeneralTodos(){
		Response response = new Response();
		List<RucGeneral> lstRucGeneral = rucGeneralServico.obtemRucGeneral(); 
		
		if(lstRucGeneral.size() > 0) {
			response.setData(lstRucGeneral);
			response.setStatus(200l);
			response.setTitulo("RUCGENERAL");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/obtemrucgeneralprotocolo/{protocolo}")
	public ResponseEntity<Response> obtemRucGeneralProtocolo(
			@PathVariable("protocolo") String strProtocolo
			){
		Response response = new Response();
		RucGeneral rucGeneral = rucGeneralServico.obtemRucGeneral(strProtocolo); 
		
		if(rucGeneral != null) {
			response.setData(rucGeneral);
			response.setStatus(200l);
			response.setTitulo("RUCGENERAL");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/obtemcompletoprotocolo/{protocolo}")
	public ResponseEntity<Response> obtemCadastroCompleto(
			@PathVariable("protocolo") String strProtocolo
			){
		Response response = new Response();
		ReginCadastroCompletoDto cadCompleto = cadastroCompletoServico.preencheCadastroCompleto(strProtocolo); 
		
		if(cadCompleto != null) {
			response.setData(cadCompleto);
			response.setStatus(200l);
			response.setTitulo("RUCGENERAL-COMPLETO");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@RequestMapping(value = "/obtemrucgeneraltodospaginado", method=RequestMethod.GET)
	public ResponseEntity<Response> listaChamado(@RequestParam(value = "pag", defaultValue = "0") int pag,
												@RequestParam(value = "tpag", defaultValue = "0") int tpag,
												@RequestParam(value = "ord", defaultValue = "id") String ord,
												@RequestParam(value = "dir", defaultValue = "DESC") String dir) throws ParseException
	{
		Page<RucGeneral> lstRucGeneral = null;
		Response response = new Response();
		PageRequest pageRequest = PageRequest.of(pag, tpag, Sort.by((dir.trim().equals("ASC") ? Sort.Direction.ASC :  Sort.Direction.DESC), ord));
		
		lstRucGeneral = rucGeneralServico.obtemRucGeneralTodosPaginado(pageRequest);
		
		response.setData(lstRucGeneral);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}	
	
	@RequestMapping(value = "/obtemrucgeneralfiltro", method=RequestMethod.POST)
	public ResponseEntity<Response> listaRucGeneralFiltro(@RequestBody PesquisaGeralDto pesquisaDto,
												@RequestParam(value = "pag", defaultValue = "0") int pag,
												@RequestParam(value = "tpag", defaultValue = "0") int tpag,
												@RequestParam(value = "ord", defaultValue = "id") String ord,
												@RequestParam(value = "dir", defaultValue = "DESC") String dir) throws ParseException
	{
		Page<RucGeneral> lstRucGeneral = null;
		Response response = new Response();
		PageRequest pageRequest = PageRequest.of(pag, tpag, Sort.by((dir.trim().equals("ASC") ? Sort.Direction.ASC :  Sort.Direction.DESC), ord));
		List<FiltroPesquisaGeral> lstFiltroPesquisa = pesquisaDto.getLstFiltroPesquisaGeral();
		if (lstFiltroPesquisa.size() == 0){
			lstRucGeneral = rucGeneralServico.obtemRucGeneralTodosPaginado(pageRequest);
		}
		else
		{	
			lstRucGeneral = rucGeneralServico.obtemRucGeneralPaginado(lstFiltroPesquisa, pageRequest);
		}
		
		response.setData(lstRucGeneral);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

}
