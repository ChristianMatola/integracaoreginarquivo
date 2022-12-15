package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Arquivo;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.ArquivoRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import br.com.marcio.reginintegracaoarquivo.security.service.UsuarioService;
import br.com.marcio.reginintegracaoarquivo.service.exception.ArquivoJaExisteException;

@Service
public class ArquivoServico {

	@Autowired
	ArquivoRepositorio arquivoRepositorio;
	
	@Autowired
	RucGeneralServico rucGeneralServico;

	@Autowired
	RucRelatProfServico rucRelatProfServico;
	
	@Autowired
	RucProfServico rucProfServico;
	
	@Autowired
	RucCompServico rucCompServico;

	@Autowired
	RucEstabServico rucEstabServico;
	
	@Autowired
	RucActvEconServico	rucActvEconServico;

	@Autowired
	TabActvEconServico	tabActvEconServico;
	
	@Autowired
	TabInformExtraJuntaServico	tabInformExtraJuntaServico;
	
	@Autowired
	PscProtEventoRfbServico pscProtEventoRfbServico;
	
	@Autowired
	UsuarioService usuarioService;
	
	public List<Arquivo> obtemArquivo() {
		return arquivoRepositorio.findAll();
	}
	
	public Page<Arquivo> obtemArquivo(Pageable pageable){
		return arquivoRepositorio.findAll(pageable);
	}

	public Arquivo obtemArquivo(Integer intIdArquivo) {
		return arquivoRepositorio.getOne(intIdArquivo);
	}

	public Arquivo obtemArquivo(String strHash) {
		return arquivoRepositorio.findByStrMd5Arquivo(strHash);
	}
	public Integer obtemArquivoQuantidade(String strHash) {
		return arquivoRepositorio.findByStrMd5ArquivoQuantidade(strHash);
	}

	public Arquivo salvarArquivo(Arquivo arquivo) {
		return arquivoRepositorio.save(arquivo);
	}
	
	public void apagarArquivo(Integer intIdArquivo) {
		arquivoRepositorio.deleteById(intIdArquivo);
	}
	public Response apagarArquivo(String protocolo) {
		String strRetorno = arquivoRepositorio.executaExclusaoArquivo(protocolo);
		Response r = new Response();
		try {
			r.setTitulo("Apaga arquivo importado");
			r.setTimesatamp(System.currentTimeMillis());
			if (strRetorno == "apagado") {
				r.setData(strRetorno);
				r.setStatus(200l);
			}
			else {
				r.setData(null);
				r.setStatus(409l);
			}
		} catch (Exception e) {
			System.out.println("Erro: " + e.getMessage());
			r.setData(null);
			r.setStatus(409l);
			r.setMensagem(e.getMessage());
		}
				
		return r;
	}
	public Response apagarArquivoId(Integer intIdArquivo) {
		Response r = new Response();
		try {
			this.apagarArquivo(intIdArquivo);
			r.setTitulo("Apaga arquivo importado");
			r.setTimesatamp(System.currentTimeMillis());
			r.setStatus(200l);
		} catch (Exception e) {
			System.out.println("Erro: " + e.getMessage());
			r.setData(null);
			r.setStatus(409l);
			r.setMensagem(e.getMessage());
		}
		
		return r;
	}

	public String verificaArquivoExisteMd5(MultipartFile arquivoImportado) {
		Integer intTotal = obtemArquivoQuantidade(Utilidade.obtemMd5Arquivo(arquivoImportado));
		if (intTotal > 0)
			throw new ArquivoJaExisteException("Este arquivo ja foi importado!");

		return "OK";
	}

	public List<Arquivo> importarArquivo(MultipartFile[] lstArquivo, String strLogin) throws IOException  {

		Response r = new Response();
		r.setTitulo("Importação de Arquivo");
		r.setTimesatamp(System.currentTimeMillis());
		
		Integer intIdUsuario = usuarioService.getUsuario(strLogin).getIntIdUsuario();
		
		List<Arquivo> arquivosImportados = new ArrayList<>();
		List<Arquivo> arquivosNaoImportados = new ArrayList<>();
		for (MultipartFile f : lstArquivo) {
			File arq = new File(f.getOriginalFilename());
			String content = new String(f.getBytes());

			String strNome = arq.getPath();
			if (!strNome.equals("")) {
				Arquivo arquivo = new Arquivo();
				Arquivo arquivoNaoImportado = new Arquivo();

				String hashString = Utilidade.obtemMd5Arquivo(f);

				Long tamanho = f.getSize();
				String tipoTamanho = Utilidade.retTipoMedidaTamanhoArquivo(tamanho);
				BigDecimal tamanhoConvertido = new BigDecimal(String
						.valueOf(Utilidade.roundDoubleUp(Utilidade.converteTamanhoArquivoByteDouble(tamanho), 1)));
				String strCaminhoPrincipal = Utilidade.salvaArquivoMultipart("", f);
				if (arquivo == null) {
					arquivo = new Arquivo();
				}

				arquivo.setStrNomeArquivo(strNome);
				arquivo.setStrMd5Arquivo(hashString);
				arquivo.setStrCaminhoArquivo(strCaminhoPrincipal);
				arquivo.setDecTamanho(tamanhoConvertido);
				arquivo.setStrTipoMedida(tipoTamanho);
				arquivo.setStrTipoArquivo(f.getContentType());
				arquivo.setDtInclusaoArquivo(new Date());
				arquivo.setIntIdUsuarioArquivo(intIdUsuario);
				arquivo.setStrSituacao("A");

				if (obtemArquivoQuantidade(arquivo.getStrMd5Arquivo()) == 0) {
					arquivo.setStrStatusImportacao("Arquivo pronto para gravação.");
					//arquivo = salvarArquivo(arquivo);
					
					try {
						Document doc = obtemConteudoArquivoXml(arquivo.getStrCaminhoArquivo(), arquivo.getIntIdArquivo(), strNome);
	
						if ((content.contains("<Ruc>") || (doc != null))) {
							arquivo = salvarArquivo(arquivo);
							arquivo = rucGeneralServico.preencheRucGeneral(doc, arquivo);
							if (arquivo.getStrStatusImportacao().trim().contains("Arquivo importado com sucesso!")) {
								RucGeneral rucGeneral = rucGeneralServico.obtemRucGeneralArquivo(arquivo.getIntIdArquivo());
								arquivo = rucRelatProfServico.preencheRucRelatProf(doc, rucGeneral.getIntIdRucGeneral(), arquivo, rucGeneral.getRgepraprotocolo());
								arquivo = rucProfServico.preencheRucProf(doc, rucGeneral.getIntIdRucGeneral(), arquivo, rucGeneral.getRgepraprotocolo());
								arquivo = rucCompServico.preencheRucComp(doc, rucGeneral.getIntIdRucGeneral(), arquivo, rucGeneral.getRgepraprotocolo());
								arquivo = rucEstabServico.preencheRucEstab(doc, rucGeneral.getIntIdRucGeneral(), arquivo, rucGeneral.getRgepraprotocolo());
								arquivo = rucActvEconServico.preencheRucActvEcon(doc, rucGeneral.getIntIdRucGeneral(), arquivo, rucGeneral.getRgepraprotocolo());
								arquivo = tabActvEconServico.preencheTabActvEcon(doc, rucGeneral.getIntIdRucGeneral(), arquivo, rucGeneral.getRgepraprotocolo());
								arquivo = tabInformExtraJuntaServico.preencheTabActvEcon(doc, rucGeneral.getIntIdRucGeneral(), arquivo, rucGeneral.getRgepraprotocolo());
								arquivo = pscProtEventoRfbServico.preenchePscProtEventoRfb(doc, rucGeneral.getIntIdRucGeneral(), arquivo, rucGeneral.getRgepraprotocolo());
								
								arquivo.setStrStatusImportacao("Arquivo importado com sucesso!");
								arquivosImportados.add(arquivo);	
							}
						}
						else
						{
							//arquivo.setStrStatusImportacao("O formato do arquivo esta incompartivel.");
							arquivoNaoImportado = arquivo;
							if(doc == null) {
								arquivoNaoImportado.setStrStatusImportacao("Erro ao obter dados do arquivo.");
								Utilidade.geraArquivo(Calendar.getInstance().getTime() + " Erro ao obter dados do arquivo. [DOC = null]", "E");
							}
							else {
								arquivoNaoImportado.setStrStatusImportacao("O formato do arquivo esta incompativel.");
								Utilidade.geraArquivo(Calendar.getInstance().getTime() + " O formato do arquivo esta incompativel.", "E");
							}
							
							arquivosNaoImportados.add(arquivoNaoImportado);
						}
					} catch (ParseException e) {
						//arquivo.setStrStatusImportacao("Erro de conversão XML.");
						arquivoNaoImportado = arquivo;
						arquivoNaoImportado.setStrStatusImportacao("Erro de conversão XML.");
						arquivosNaoImportados.add(arquivoNaoImportado);
						Utilidade.geraArquivo(Calendar.getInstance().getTime() + " Erro de conversão XML.", "E");
						//throw new ArquivoFormatoIncorretoException("Erro de conversão XML.");
					}
				}   
				else
				{
					arquivoNaoImportado = arquivo;
					arquivoNaoImportado .setStrStatusImportacao("O arquivo já foi importado.");
					arquivosNaoImportados.add(arquivoNaoImportado);
				    //throw new ArquivoJaExisteException("");
				}

				// rucGeneral = rucGeneralService.salvarRucGeneral(rucGeneral)
			}
		}
		//arquivos = arquivoRepositorio.saveAll(arquivos);
		if (arquivosNaoImportados.size() > 0) {
			for (Arquivo arquivo2 : arquivosNaoImportados) {
				arquivosImportados.add(arquivo2);
			}
		}
			
		return arquivosImportados;
	}
	
	private Document obtemConteudoArquivoXml(String strCaminhoPrincipal, Integer intIdArquivo, String strNomeArquivo) 
	{
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = null;
		try {
			db = dbf.newDocumentBuilder();
		} catch (ParserConfigurationException e1) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " obtemConteudoArquivoXml TRY#1 - " + e1.getMessage(), "E");
			return null;
		}
		Document doc = null;
		InputStream targetStream = null;
		Element raiz;
		try
		{
			targetStream = new FileInputStream(strCaminhoPrincipal);
			doc = db.parse(targetStream);
		    raiz = doc.getDocumentElement();
		    
		} 
		catch (Exception e) 
		{
			//apagarArquivo(intIdArquivo);
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " obtemConteudoArquivoXml TRY#2 - " + e.getMessage(), "E");
			try {
				targetStream.close();
			} catch (IOException e1) {
				Utilidade.geraArquivo(Calendar.getInstance().getTime() + " obtemConteudoArquivoXml TRY#3 - " + e.getMessage(), "E");
				return null;
			}
			//throw new ArquivoFormatoIncorretoException("Arquivo no formato incorreto!");
		}
		
		return doc;
	}
	
	public Response obtemArquivoComProblema(
			PageRequest pageRequest) {
		 
		Response r = new Response();
		
		r.setTitulo("Obtem Arquivo com problema de importação");
		r.setTimesatamp(System.currentTimeMillis());
		r.setStatus(200l);
		r.setData(arquivoRepositorio.obtemArquivoErroImportacao(pageRequest));
		return r;
	}
}

