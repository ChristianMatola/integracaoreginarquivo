package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Arquivo;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TabActvEcon;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.TabActvAconRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;
import br.com.marcio.reginintegracaoarquivo.service.exception.TabActvEconErroImportacaoException;

@Service
public class TabActvEconServico {
	@Autowired
	TabActvAconRepositorio tabActvEconRepositorio;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	public List<TabActvEcon> buscaCodigoRucGeneral(Integer intIdcodigo)
	{
		return tabActvEconRepositorio.findByIntIdRucGeneral(intIdcodigo);
	}
	public TabActvEcon buscaAtividadeCodigo(String strCodigo)
	{
		return tabActvEconRepositorio.buscaPorCodigo(strCodigo);
	}
	
	public TabActvEcon obtemTabActvEcon(Integer intRucGeneral, String strCodAtividade)
	{
		return tabActvEconRepositorio.findTabActvEconRugGeneralCodAtividade(intRucGeneral, strCodAtividade);
	}
	
	private TabActvEcon salvarTabActvEcon(TabActvEcon tabActvEcon) {
		return tabActvEconRepositorio.save(tabActvEcon);
	}

	public List<TabActvEcon> obtemTabActvAcon(Integer intIdRucGeneral){
		
		return tabActvEconRepositorio.findByIntIdRucGeneral(intIdRucGeneral);
	}
	public Arquivo preencheTabActvEcon(Document doc, Integer intIdRucGeneral, Arquivo arquivo, String strProtocolo) throws ParseException {

		List<TabActvEcon> lstTabActvEcon = new ArrayList<TabActvEcon>();
		try {
			
	        NodeList dadosLoteNodeList = doc.getElementsByTagName("TAB_ACTV_ECON");

	        int intTamanho = dadosLoteNodeList.getLength();
	        for (int i = 0; i < intTamanho; i++) 
	        {
	            Element eElement = (Element) dadosLoteNodeList.item(i);
	            TabActvEcon tabActvEcon = new TabActvEcon(); 
	            //private Integer intIdRucProf;
	            //private Integer intIdRucGeneral_RucProf;
	            tabActvEcon.setTae_cod_actvd(eElement.getElementsByTagName("tae_cod_actvd".toUpperCase()).item(0).getTextContent());
	            tabActvEcon.setTae_desc(eElement.getElementsByTagName("tae_desc".toUpperCase()).item(0).getTextContent());
	            tabActvEcon.setTae_taf_form_ativ(eElement.getElementsByTagName("tae_taf_form_ativ".toUpperCase()).item(0).getTextContent());
	            tabActvEcon.setTae_status(
	                        Integer.parseInt(
	                                (eElement.getElementsByTagName("tae_status".toUpperCase()).getLength() == 0 | eElement.getElementsByTagName("tae_status".toUpperCase()).item(0).getTextContent() == "" 
	                                ? "0" 
	                                : eElement.getElementsByTagName("tae_status".toUpperCase()).item(0).getTextContent())));  
	                    
	            tabActvEcon.setTae_desc_adicional(
	                        Integer.parseInt(
	                                (eElement.getElementsByTagName("tae_desc_adicional".toUpperCase()).getLength() == 0 | eElement.getElementsByTagName("tae_desc_adicional".toUpperCase()).item(0).getTextContent() == "" 
	                                ? "0" 
	                                : eElement.getElementsByTagName("tae_desc_adicional".toUpperCase()).item(0).getTextContent())));  
	                    
	            tabActvEcon.setTae_versao(eElement.getElementsByTagName("tae_versao".toUpperCase()).item(0).getTextContent());
	            tabActvEcon.setTae_flag_mei(
	                        Integer.parseInt(
	                                (eElement.getElementsByTagName("tae_flag_mei".toUpperCase()).getLength() == 0 | eElement.getElementsByTagName("tae_flag_mei".toUpperCase()).item(0).getTextContent() == "" 
	                                ? "0" 
	                                : eElement.getElementsByTagName("tae_flag_mei".toUpperCase()).item(0).getTextContent())));  
	            tabActvEcon.setIntIdRucGeneral(intIdRucGeneral);

	            lstTabActvEcon.add(tabActvEcon);
	        }
		} catch (

		Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			//throw new TabActvEconErroImportacaoException("Seguimento TabActvEcon - " + e.getMessage());
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " preencheTabActvEcon - [" + strProtocolo + "]" + e.getMessage(), "E");
			arquivo.setStrStatusImportacao("Seguimento TabActvEcon - " + e.getMessage());
		}
		if (lstTabActvEcon.size() > 0) {
			tabActvEconRepositorio.saveAll(lstTabActvEcon);
		}

		return arquivo;
	}
}
