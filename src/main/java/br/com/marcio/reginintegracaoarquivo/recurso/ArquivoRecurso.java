package br.com.marcio.reginintegracaoarquivo.recurso;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.com.marcio.reginintegracaoarquivo.modelo.Arquivo;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import br.com.marcio.reginintegracaoarquivo.servico.ArquivoServico;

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
}
