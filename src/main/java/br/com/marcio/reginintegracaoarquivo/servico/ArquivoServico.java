package br.com.marcio.reginintegracaoarquivo.servico;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import br.com.marcio.reginintegracaoarquivo.modelo.Arquivo;
import br.com.marcio.reginintegracaoarquivo.modelo.RucActvEcon;
import br.com.marcio.reginintegracaoarquivo.modelo.RucComp;
import br.com.marcio.reginintegracaoarquivo.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.modelo.RucProf;
import br.com.marcio.reginintegracaoarquivo.modelo.RucRelatProf;
import br.com.marcio.reginintegracaoarquivo.modelo.TabActvEcon;
import br.com.marcio.reginintegracaoarquivo.modelo.TabInformExtraJunta;
import br.com.marcio.reginintegracaoarquivo.repositorio.ArquivoRepositorio;
import br.com.marcio.reginintegracaoarquivo.security.service.UsuarioService;
import br.com.marcio.reginintegracaoarquivo.service.exception.ArquivoFormatoIncorretoException;
import br.com.marcio.reginintegracaoarquivo.service.exception.ArquivoJaExisteException;
import br.com.marcio.reginintegracaoarquivo.util.Utilidade;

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

	public String verificaArquivoExisteMd5(MultipartFile arquivoImportado) {
		Integer intTotal = obtemArquivoQuantidade(Utilidade.obtemMd5Arquivo(arquivoImportado));
		if (intTotal > 0)
			throw new ArquivoJaExisteException("Este arquivo ja foi importado!");

		return "OK";
	}

	public List<Arquivo> importarArquivo(MultipartFile[] lstArquivo, String strLogin) throws IOException  {

		Integer intIdUsuario = usuarioService.getUsuario(strLogin).getIntIdUsuario();
		
		List<Arquivo> arquivos = new ArrayList<>();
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

				if (obtemArquivoQuantidade(arquivo.getStrMd5Arquivo()) == 0) {
					arquivo.setStrStatusImportacao("Arquivo pronto para gravação.");
					//arquivo = salvarArquivo(arquivo);
					
					try {
						Document doc = obtemConteudoArquivoXml(arquivo.getStrCaminhoArquivo(), arquivo.getIntIdArquivo());
	
						if (content.contains("<Ruc>")) {
							arquivo = salvarArquivo(arquivo);
							arquivo = rucGeneralServico.preencheRucGeneral(doc, arquivo);
							RucGeneral rucGeneral = rucGeneralServico.obtemRucGeneralArquivo(arquivo.getIntIdArquivo());
							arquivo = rucRelatProfServico.preencheRucRelatProf(doc, rucGeneral.getIntIdRucGeneral(), arquivo);
							arquivo = rucProfServico.preencheRucProf(doc, rucGeneral.getIntIdRucGeneral(), arquivo);
							arquivo = rucCompServico.preencheRucComp(doc, rucGeneral.getIntIdRucGeneral(), arquivo);
							arquivo = rucEstabServico.preencheRucEstab(doc, rucGeneral.getIntIdRucGeneral(), arquivo);
							arquivo = rucActvEconServico.preencheRucActvEcon(doc, rucGeneral.getIntIdRucGeneral(), arquivo);
							arquivo = tabActvEconServico.preencheTabActvEcon(doc, rucGeneral.getIntIdRucGeneral(), arquivo);
							arquivo = tabInformExtraJuntaServico.preencheTabActvEcon(doc, rucGeneral.getIntIdRucGeneral(), arquivo);
							arquivo = pscProtEventoRfbServico.preenchePscProtEventoRfb(doc, rucGeneral.getIntIdRucGeneral(), arquivo);
							
							arquivo.setStrStatusImportacao("Arquivo importado com sucesso!");
							arquivos.add(arquivo);	
						}
						else
						{
							//arquivo.setStrStatusImportacao("O formato do arquivo esta incompartivel.");
							arquivoNaoImportado = arquivo;
							arquivoNaoImportado.setStrStatusImportacao("O formato do arquivo esta incompartivel.");
							arquivosNaoImportados.add(arquivoNaoImportado);
						}
					} catch (ParseException e) {
						//arquivo.setStrStatusImportacao("Erro de conversão XML.");
						arquivoNaoImportado = arquivo;
						arquivoNaoImportado .setStrStatusImportacao("Erro de conversão XML.");
						arquivosNaoImportados.add(arquivoNaoImportado);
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
				arquivos.add(arquivo2);
			}
		}
			
		return arquivos;
	}
	
	private Document obtemConteudoArquivoXml(String strCaminhoPrincipal, Integer intIdArquivo) 
	{
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = null;
		try {
			db = dbf.newDocumentBuilder();
		} catch (ParserConfigurationException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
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
			apagarArquivo(intIdArquivo);
			try {
				targetStream.close();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			//throw new ArquivoFormatoIncorretoException("Arquivo no formato incorreto!");
		}
		
		return doc;
	}
}

