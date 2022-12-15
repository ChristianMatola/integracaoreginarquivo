package br.com.marcio.reginintegracaoarquivo.padrao.servico;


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
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TabInformExtraJunta;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.TabInformExtraJuntaRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;

@Service
public class TabInformExtraJuntaServico {
	@Autowired
	TabInformExtraJuntaRepositorio tabInformExtraJuntaRepositorio;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	public List<TabInformExtraJunta> obtemTabInformExtraJunta(){
		return tabInformExtraJuntaRepositorio.findAll();
	}
	public List<TabInformExtraJunta> obtemTabInformExtraJuntaRucGeneral(Integer intIdRucGeneral){
		return tabInformExtraJuntaRepositorio.findByIntIdRucGeneral(intIdRucGeneral);
	}
	public TabInformExtraJunta obtemTabInformExtraJunta(Integer intIdRucGeneral, String strDocumento)
	{
		return tabInformExtraJuntaRepositorio.findTabInformExtraJuntaIndividual(intIdRucGeneral, strDocumento);
	}
	public TabInformExtraJunta obtemTabInformExtraJunta(String strProtocolo) {
		return tabInformExtraJuntaRepositorio.findByTieprotocolo(strProtocolo);
	}

	public List<TabInformExtraJunta> obtemTabInformExtraJunta(Integer intRucGeneral) {
		return tabInformExtraJuntaRepositorio.findByIntIdRucGeneral(intRucGeneral);
	}
	
	private TabInformExtraJunta salvarTabInformExtraJunta(TabInformExtraJunta tabInformExtraJunta) {
		return tabInformExtraJuntaRepositorio.save(tabInformExtraJunta);
	}

	public Arquivo preencheTabActvEcon(Document doc, Integer intIdRucGeneral, Arquivo arquivo, String strProtocolo) {

		List<TabInformExtraJunta> lstTabInformExtraJunta = new ArrayList<TabInformExtraJunta>();
		try {
			
			NodeList dadosLoteNodeList = doc.getElementsByTagName("TAB_INFORM_EXTRA_JUNTA");

	        int intTamanho = dadosLoteNodeList.getLength();
	        for (int i = 0; i < intTamanho; i++) 
	        {
	            Element eElement = (Element) dadosLoteNodeList.item(i);
	            TabInformExtraJunta tabInformExtraJunta = new TabInformExtraJunta(); 
	            
	            tabInformExtraJunta.setTieprotocolo(eElement.getElementsByTagName("TIE_PROTOCOLO".toUpperCase()).item(0).getTextContent());
	            tabInformExtraJunta.setTie_cpf_cnpj(eElement.getElementsByTagName("TIE_CPF_CNPJ".toUpperCase()).item(0).getTextContent());
	            tabInformExtraJunta.setTie_tipo_relacao(Integer.parseInt(
	                                (eElement.getElementsByTagName("TIE_TIPO_RELACAO".toUpperCase()).getLength() == 0 | eElement.getElementsByTagName("TIE_TIPO_RELACAO".toUpperCase()).item(0).getTextContent() == "" 
	                                ? "0" 
	                                : eElement.getElementsByTagName("TIE_TIPO_RELACAO".toUpperCase()).item(0).getTextContent())));
	            tabInformExtraJunta.setTie_ddd_fone1(
	                                    ((eElement.getElementsByTagName("TIE_DDD_FONE1").getLength() == 0 || (eElement.getElementsByTagName("TIE_DDD_FONE1").getLength() > 0) & eElement.getElementsByTagName("TIE_DDD_FONE1").item(0).getTextContent().equals(""))) 
	                                    ? "" 
	                                    : eElement.getElementsByTagName("TIE_DDD_FONE1").item(0).getTextContent());
	                    
	            tabInformExtraJunta.setTie_fone1(
	                                    ((eElement.getElementsByTagName("TIE_FONE1").getLength() == 0 || (eElement.getElementsByTagName("TIE_FONE1").getLength() > 0) & eElement.getElementsByTagName("TIE_FONE1").item(0).getTextContent().equals(""))) 
	                                    ? "" 
	                                    : eElement.getElementsByTagName("TIE_FONE1").item(0).getTextContent());

	            tabInformExtraJunta.setTie_ddd_fone2(
	                                    ((eElement.getElementsByTagName("TIE_DDD_FONE2").getLength() == 0 || (eElement.getElementsByTagName("TIE_DDD_FONE2").getLength() > 0) & eElement.getElementsByTagName("TIE_DDD_FONE2").item(0).getTextContent().equals(""))) 
	                                    ? "" 
	                                    : eElement.getElementsByTagName("TIE_DDD_FONE2").item(0).getTextContent());
	            tabInformExtraJunta.setTie_fone2(
	                                    ((eElement.getElementsByTagName("TIE_FONE2").getLength() == 0 || (eElement.getElementsByTagName("TIE_FONE2").getLength() > 0) & eElement.getElementsByTagName("TIE_FONE2").item(0).getTextContent().equals(""))) 
	                                    ? "" 
	                                    : eElement.getElementsByTagName("TIE_FONE2").item(0).getTextContent());

	            tabInformExtraJunta.setTie_ddd_fax(
	                                    ((eElement.getElementsByTagName("TIE_DDD_FAX").getLength() == 0 || (eElement.getElementsByTagName("TIE_DDD_FAX").getLength() > 0) & eElement.getElementsByTagName("TIE_DDD_FAX").item(0).getTextContent().equals(""))) 
	                                    ? "" 
	                                    : eElement.getElementsByTagName("TIE_DDD_FAX").item(0).getTextContent());
	            tabInformExtraJunta.setTie_fax(
	                                    ((eElement.getElementsByTagName("TIE_FAX").getLength() == 0 || (eElement.getElementsByTagName("TIE_FAX").getLength() > 0) & eElement.getElementsByTagName("TIE_FAX").item(0).getTextContent().equals(""))) 
	                                    ? "" 
	                                    : eElement.getElementsByTagName("TIE_FAX").item(0).getTextContent());                    
	            tabInformExtraJunta.setTie_tipo_unidade(eElement.getElementsByTagName("TIE_TIPO_UNIDADE".toUpperCase()).item(0).getTextContent());
	            tabInformExtraJunta.setTie_orgao_registro(eElement.getElementsByTagName("TIE_ORGAO_REGISTRO".toUpperCase()).item(0).getTextContent());
	            tabInformExtraJunta.setTie_cnpj_registro(eElement.getElementsByTagName("TIE_CNPJ_REGISTRO".toUpperCase()).item(0).getTextContent());
	            tabInformExtraJunta.setTie_forma_atuacao(eElement.getElementsByTagName("TIE_FORMA_ATUACAO".toUpperCase()).item(0).getTextContent());
	            tabInformExtraJunta.setTie_email(eElement.getElementsByTagName("TIE_EMAIL".toUpperCase()).item(0).getTextContent());
	            tabInformExtraJunta.setTie_distrito(
	                                    ((eElement.getElementsByTagName("TIE_DISTRITO").getLength() == 0 || (eElement.getElementsByTagName("TIE_DISTRITO").getLength() > 0) & eElement.getElementsByTagName("TIE_DISTRITO").item(0).getTextContent().equals(""))) 
	                                    ? "" 
	                                    : eElement.getElementsByTagName("TIE_DISTRITO").item(0).getTextContent());                                        
	            tabInformExtraJunta.setTie_tipo_estab_rfb(
	                                    ((eElement.getElementsByTagName("TIE_TIPO_ESTAB_RFB").getLength() == 0 || (eElement.getElementsByTagName("TIE_TIPO_ESTAB_RFB").getLength() > 0) & eElement.getElementsByTagName("TIE_TIPO_ESTAB_RFB").item(0).getTextContent().equals(""))) 
	                                    ? "" 
	                                    : eElement.getElementsByTagName("TIE_TIPO_ESTAB_RFB").item(0).getTextContent());
	            tabInformExtraJunta.setTie_forma_atuacao(eElement.getElementsByTagName("TIE_FORMA_ATUACAO_OUTROS".toUpperCase()).item(0).getTextContent());
	            tabInformExtraJunta.setIntIdRucGeneral(intIdRucGeneral);
	            lstTabInformExtraJunta.add(tabInformExtraJunta);
	        }
		} catch (

		Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			//throw new TabInformExtraJuntaErroImportacaoException("Seguimento TabInformExtraJunta - " + e.getMessage());
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " preencheTabActvEcon - [" + strProtocolo + "]" + e.getMessage(), "E");
			arquivo.setStrStatusImportacao("Seguimento TabInformExtraJunta - " + e.getMessage());
		}
		if (lstTabInformExtraJunta.size() > 0) {
			tabInformExtraJuntaRepositorio.saveAll(lstTabInformExtraJunta);
		}
			
			

		return arquivo;
	}
}
