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
import br.com.marcio.reginintegracaoarquivo.modelo.TipoEmpresa;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import br.com.marcio.reginintegracaoarquivo.servico.TipoEmpresaServico;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value="api/reginimportacaoarquivo/tipoempresa")
public class TipoEmpresaRecurso {
	
	@Autowired
	TipoEmpresaServico tipoEmpresaServico;  
	
	@GetMapping("/obtemtipoempresatodos")
	public ResponseEntity<Response> obtemTipoEmpresaTodos(){
		Response response = new Response();
		List<TipoEmpresa> lstTipoEmpresa = tipoEmpresaServico.obtemTipoEmpresa();
		
		if(lstTipoEmpresa.size() > 0) {
			response.setData(lstTipoEmpresa);
			response.setStatus(200l);
			response.setTitulo("TIPO DE EMPRESA - TODOS");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/obtemtipoempresaunico/{codigo}")
	public ResponseEntity<Response> obtemTipoContribuinteUnico(
			@PathVariable("codigo") Integer codigo
			){
		Response response = new Response();
		TipoEmpresa tipoEmpresa = tipoEmpresaServico.obtemTipoEmpresa(codigo);
		
		if(tipoEmpresa != null) {
			response.setData(tipoEmpresa);
			response.setStatus(200l);
			response.setTitulo("TIPO DE EMPRESA - UNICO");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@PostMapping("/cadastratipoempresa")
	public ResponseEntity<Response> salvaTipoEmpresa(
			@Valid @RequestBody TipoEmpresa tipoEmpresa){
		Response response = new Response();
		tipoEmpresa = tipoEmpresaServico.salvaTipoEmpresa(tipoEmpresa);
		
		if(tipoEmpresa != null) {
			response.setData(tipoEmpresa);
			response.setStatus(200l);
			response.setTitulo("TIPO DE EMPRESA - SALVA");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
