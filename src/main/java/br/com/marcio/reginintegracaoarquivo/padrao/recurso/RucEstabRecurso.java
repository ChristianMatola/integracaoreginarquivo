package br.com.marcio.reginintegracaoarquivo.padrao.recurso;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.RucEstabServico;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.RucGeneralServico;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value="api/reginimportacaoarquivo/rucestab")
public class RucEstabRecurso {
	
	@Autowired
	RucEstabServico rucEstabServico;
	
	@GetMapping("/obtemrucestabtodos")
	public ResponseEntity<Response> obtemRucEstabTodos(){
		Response response = new Response();
		List<RucEstab> lstRucEstab = rucEstabServico.obtemRucEstab(); 
		
		if(lstRucEstab.size() > 0) {
			response.setData(lstRucEstab);
			response.setStatus(200l);
			response.setTitulo("RUCESTAB");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/obtemrucestabprotocolo/{protocolo}")
	public ResponseEntity<Response> obtemRucEstabProtocolo(
			@PathVariable("protocolo") String strProtocolo
			){
		Response response = new Response();
		RucEstab rucEstab = rucEstabServico.obtemRucEstab(strProtocolo); 
		
		if(rucEstab != null) {
			response.setData(rucEstab);
			response.setStatus(200l);
			response.setTitulo("RUCESTAB");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
