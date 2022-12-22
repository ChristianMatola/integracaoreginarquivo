package br.com.marcio.reginintegracaoarquivo.padrao.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import br.com.marcio.reginintegracaoarquivo.padrao.servico.ConfiguracaoServico;
import br.com.marcio.reginintegracaoarquivo.security.config.ConfigProperties;

public class Utilidade {
	
	@Autowired
	ConfiguracaoServico configuracaoService;
	
	//static String caminhoArquivo    = "C:\\DbnovaRegin\\Log\\log_DBNovaReginParecer.txt";
	//static String caminhoArquivoLog = "C:\\DbnovaRegin\\Log\\log_Processamento_DBNovaReginParecer.txt";

	static String caminhoArquivo    = "C:\\dbnova\\API\\reginimportacao\\arquivos\\log\\log_DB.txt";
	static String caminhoArquivoLog = "C:\\dbnova\\API\\reginimportacao\\arquivos\\log\\log_Processamento_DB.txt";

	
	private static String upload_caminho;


	@Value("${upload_caminho}")
	    public void setUpload_caminho(String upload_caminho) {
	        this.upload_caminho = upload_caminho;
	    }
	
	  
	public static String geraArquivo(String strTexto, String strTipo) {

		String caminho = "";
		FileWriter arq = null;

		try {
			if (strTipo.equals("E"))
				caminho = caminhoArquivo;
			else
				caminho = caminhoArquivoLog;

			arq = new FileWriter(caminho, true);
			BufferedWriter arquivo = new BufferedWriter(arq);
			arquivo.write(new Date() + strTexto);
			arquivo.newLine();
			arquivo.close();
			arq.close();
		} catch (IOException ex) {
			Logger.getLogger(Utilidade.class.getName()).log(Level.SEVERE, null, ex);
			// Utilidade.geraArquivo(Calendar.getInstance().getTime() + " Erro Gerar Arquivo
			// Log.: " + ex.getCause().getMessage());
		}

//	        PrintWriter gravarArq = new PrintWriter(arq);
//	        gravarArq.printf(strTexto);

		return "ok";
	}
	
	@Value("${upload.caminho}")
    private static String path;

	public static double roundDoubleUp(double value, int places) 
	{
	    if (places < 0) throw new IllegalArgumentException();

	    BigDecimal bd = new BigDecimal(value);
	    bd = bd.setScale(places, RoundingMode.HALF_UP);
	    return bd.doubleValue();
	}
	
	public static String retTipoMedidaTamanhoArquivo(Long tamanho)
	{
		String[] sizes = {"Bytes", "KB", "MB", "GB", "TB", "PB", "EB", "ZB", "YB"};
		int i = (int) Math.floor(Math.log(tamanho) / Math.log(1024));
		return sizes[i];
	}
	
	public static double converteTamanhoArquivoByteDouble(Long tamanho)
	{
		int i = (int) Math.floor(Math.log(tamanho) / Math.log(1024));
		return tamanho / Math.pow(1024, i);
	}
	

	public static String salvaArquivoMultipart(String strDiretorio, MultipartFile arquivo)
	{
		
		//System.out.println("========== Caminho Arquivo: " + path);
		
		strDiretorio = ConfigProperties.uploadCaminhoArquivo;
				//getProperty("userBucket.path"); 
				//upload_caminho; //ppp.retrievePropertyOne();
				//getConfigValue("upload.caminho"); //"D:\\dbnova\\download\\";
		//strDiretorio = "c:\\dbnova\\sistemas\\projetos\\arquivo_upload\\";
		//System.out.println("xxxxxxxxxx Caminho Arquivo: " + strDiretorio);
		Path diretorioPath = Paths.get(strDiretorio, "\\");
		Path arquivoPath   = diretorioPath.resolve(arquivo.getOriginalFilename());
		
		try 
		{
			Files.createDirectories(diretorioPath);
			arquivo.transferTo(arquivoPath.toFile());
		} 
		catch (Exception e) 
		{
			throw new RuntimeException("Problemas na tentativa de salvar o arquivo");
		}
		return arquivoPath.toString();
	}
	
	public static Document convertStringToXMLDocument(String xmlString)
    {
        //Parser that produces DOM object trees from XML content
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
         
        //API to obtain DOM Document instance
        DocumentBuilder builder = null;
        try
        {
            //Create DocumentBuilder with default configuration
            builder = factory.newDocumentBuilder();
             
            //Parse the content to Document object
            Document doc = builder.parse(new InputSource(new StringReader(xmlString)));
            return doc;
        }
        catch (Exception e)
        {
           // e.printStackTrace();
            geraArquivo(Calendar.getInstance().getTime() + " Erro convertStringToXMLDocument.", "E");
        }
        return null;
    }
	
	public static String obtemMd5Arquivo(MultipartFile arquivo) {
		
		byte[] uploadBytes = null;
		try {
			uploadBytes = arquivo.getBytes();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		MessageDigest md5 = null;
		try {
			md5 = MessageDigest.getInstance("MD5");
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		byte[] digest = md5.digest(uploadBytes);
		String hashString = new BigInteger(1, digest).toString(16);
		
		return hashString;
	}
}
