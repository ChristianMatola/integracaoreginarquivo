package br.com.marcio.reginintegracaoarquivo.padrao.recurso;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto.CadastroAlvaraWebDto;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.CadastroGeralServico;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.ProcessaDadosServico;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import net.sf.jasperreports.engine.JRException;

@RestController 
@CrossOrigin(origins = "*")
@RequestMapping(value="api/reginimportacaoarquivo/cadastroelotech")
public class CadastroRecurso {
	
	@Autowired
	ProcessaDadosServico processaDadosServico;

	@GetMapping(value = "/cadastrar/{protocolo}")
	public ResponseEntity<Response> salvarCadastro(@PathVariable("protocolo") String protocolo)
	{
		Response resp = new Response<>();
		ArrayList<String> lstErro = new ArrayList<>();
		//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ProcessamentoDados [Protocolo - ".concat(rucGeneral.getRgePraProtocolo()).concat("]"), "P");
		Integer intRetorno = processaDadosServico.validacaoPrimaria(protocolo);
		Integer intForcar = 1;
		if (intRetorno == null || intForcar == 1)
			resp = processaDadosServico.processamentoDados(protocolo, intForcar);
		
		
		//lstErro.add(intRetorno.toString());
		
		//ModelAndView mv = new ModelAndView("redirect:/dados/" + intCodigo);
		//return mv;
		//resp.setErrors(lstErro);
		//resp.setData(intRetorno.toString());

		
		return ResponseEntity.status(HttpStatus.OK).body(resp);
	}
	
}
