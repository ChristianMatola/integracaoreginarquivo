package br.com.marcio.reginintegracaoarquivo.recurso;

import java.util.List;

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

import br.com.marcio.reginintegracaoarquivo.modelo.TipoContribuinte;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import br.com.marcio.reginintegracaoarquivo.servico.TipoContribuinteServico;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value="api/reginimportacaoarquivo/tipocontribuinte")
public class TipoContribuinteRecurso {
	
	@Autowired
	TipoContribuinteServico tipoContribuinteServico;  
	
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
}
