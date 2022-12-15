package br.com.marcio.reginintegracaoarquivo.padrao.recurso;

import java.io.IOException;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Arquivo;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto.PesquisaGeralDto;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.ArquivoServico;
import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value="api/reginimportacaoarquivo/arquivo")
public class ArquivoRecurso {

	@Autowired
	ArquivoServico arquivoServico;
	
	@GetMapping("/obtemarquivotodos")
	public ResponseEntity<Response> obtemArquivosTodos(){
		Response response = new Response();
		List<Arquivo> lstArquivo = arquivoServico.obtemArquivo();
		
		if(lstArquivo.size() > 0) {
			response.setData(lstArquivo);
			response.setStatus(200l);
			response.setTitulo("ARQUIVOS");
			response.setTimesatamp(System.currentTimeMillis());
		}
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@RequestMapping(value = "/obtemarquivotodospaginado", method=RequestMethod.GET)
	public ResponseEntity<Response> pesquisaArquivoTodosPaginado(
			@RequestParam(value = "pag", defaultValue = "0") int pag,
			@RequestParam(value = "tpag", defaultValue = "0") int tpag,
			@RequestParam(value = "ord", defaultValue = "id") String ord,
			@RequestParam(value = "dir", defaultValue = "DESC") String dir
			) throws ParseException
	{
		Page<Arquivo> lstArquivo = null;
		Response response = new Response();
		PageRequest pageRequest = PageRequest.of(pag, tpag, Sort.by((dir.trim().equals("ASC") ? Sort.Direction.ASC :  Sort.Direction.DESC), ord));
		lstArquivo = arquivoServico.obtemArquivo(pageRequest);
		response.setData(lstArquivo);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@PostMapping("/uploadarquivo/{login}")
	public ResponseEntity<Response> uploadArquivo(
			@PathVariable("login") String login,
			@RequestParam("arquivoProtocolo") MultipartFile[] lstArquivo) throws IOException {
		
		Response response = new Response();
		List<Arquivo> arquivos = arquivoServico.importarArquivo(lstArquivo, login);
		
		response.setData(arquivos);
		response.setStatus(200l);
		response.setTimesatamp(System.currentTimeMillis());
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/apagararquivo/{protocolo}")
	public ResponseEntity<Response> apagaArquivo(
			@PathVariable("protocolo") String protocolo){
		
		Response response = new Response();
		response = arquivoServico.apagarArquivo(protocolo);
		
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	@GetMapping("/apagararquivoid/{idArquivo}")
	public ResponseEntity<Response> apagaArquivoId(
			@PathVariable("idArquivo") Integer intIdArquivo){
		
		Response response = new Response();
		response = arquivoServico.apagarArquivoId(intIdArquivo);
		
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@PostMapping("/validaarquivoexistente")
	public ResponseEntity<Response> validaArquivoExiste(
			@RequestParam("arquivoProtocolo") MultipartFile arquivoImportado){
		
		Response response = new Response();
		if (arquivoServico.verificaArquivoExisteMd5(arquivoImportado).equals("OK")) {
			response.setData("OK");
			response.setMensagem("OK");
			response.setStatus(200l);
			response.setTitulo("Arquivo não existe!");
			response.setTimesatamp(System.currentTimeMillis());
		}    
		
		return  ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/obtemArquivoSemImportacao")
	public ResponseEntity<Response> obtemArquivoSemImportacao(
			@RequestParam(value = "pag", defaultValue = "0") int pag,
			@RequestParam(value = "tpag", defaultValue = "0") int tpag,
			@RequestParam(value = "ord", defaultValue = "id") String ord,
			@RequestParam(value = "dir", defaultValue = "DESC") String dir
			){
		Response r = new Response();
		
		PageRequest pageRequest = PageRequest.of(pag, tpag, Sort.by((dir.trim().equals("ASC") ? Sort.Direction.ASC :  Sort.Direction.DESC), ord));
		r = arquivoServico.obtemArquivoComProblema(pageRequest);
		return  ResponseEntity.status(HttpStatus.OK).body(r);
	}
}
