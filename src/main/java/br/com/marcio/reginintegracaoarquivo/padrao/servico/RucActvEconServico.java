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
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucActvEcon;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.RucActvAconRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;

@Service
public class RucActvEconServico {
	@Autowired
	RucActvAconRepositorio rucActvEconRepositorio;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	public List<RucActvEcon> buscaCodigoRucGeneral(Integer intIdcodigo)
	{
		return rucActvEconRepositorio.buscarIntIdRucGeneral(intIdcodigo);
	}
	
	private RucActvEcon salvarRucActvEcon(RucActvEcon rucActvEcon) {
		return rucActvEconRepositorio.save(rucActvEcon);
	}

	public Arquivo preencheRucActvEcon(Document doc, Integer intIdRucGeneral, Arquivo arquivo, String strProtocolo) throws ParseException {

		List<RucActvEcon> lstRucActvEcon = new ArrayList<RucActvEcon>();
		try {
			
	        NodeList dadosLoteNodeList = doc.getElementsByTagName("RUC_ACTV_ECON");

	        int intTamanho = dadosLoteNodeList.getLength();
	        for (int i = 0; i < intTamanho; i++) 
	        {
	            Element eElement = (Element) dadosLoteNodeList.item(i);
	            RucActvEcon rucActvEcon = new RucActvEcon(); 
	            
	            rucActvEcon.setRae_rge_pra_protocolo(eElement.getElementsByTagName("RAE_RGE_PRA_PROTOCOLO".toUpperCase()).item(0).getTextContent());
	            rucActvEcon.setRae_tae_cod_actvd(eElement.getElementsByTagName("Rae_tae_cod_actvd".toUpperCase()).item(0).getTextContent());
	            rucActvEcon.setRae_calif_actv(eElement.getElementsByTagName("rae_calif_actv".toUpperCase()).item(0).getTextContent());
	            rucActvEcon.setRae_porcent( new BigDecimal(
	                                           (eElement.getElementsByTagName("rae_porcent".toUpperCase()).getLength() == 0 | eElement.getElementsByTagName("rae_porcent".toUpperCase()).item(0).getTextContent() == "" 
	                                           ? "0"
	                                           : eElement.getElementsByTagName("rae_porcent".toUpperCase()).item(0).getTextContent())).divide(new BigDecimal("10")));
	                    
	            rucActvEcon.setRae_fec_actl(formato
						.parse((eElement.getElementsByTagName("RAE_FEC_ACTL").getLength() == 0 || eElement.getElementsByTagName("RAE_FEC_ACTL").item(0).getTextContent() == ""
						? "1900-01-01"
						: eElement.getElementsByTagName("RAE_FEC_ACTL").item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(eElement.getElementsByTagName("RAE_FEC_ACTL").item(0).getTextContent().toString().substring(4, 6)
										.concat("-").concat(eElement.getElementsByTagName("RAE_FEC_ACTL").item(0).getTextContent()
												.toString().substring(6, 8))))));
	            rucActvEcon.setRae_tus_cod_usr(eElement.getElementsByTagName("rae_tus_cod_usr".toUpperCase()).item(0).getTextContent());
	            rucActvEcon.setIntIdRucGeneral(intIdRucGeneral);
	            lstRucActvEcon.add(rucActvEcon);
	        }
		} catch (

		Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			//throw new RucActvEconErroImportacaoException("Seguimento RucActvEcon - " + e.getMessage());
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " preencheRucActvEcon - [" + strProtocolo + "]" + e.getMessage(), "E");
			arquivo.setStrStatusImportacao("Seguimento RucActvEcon - " + e.getMessage());
		}
		if (lstRucActvEcon.size() > 0) {
			rucActvEconRepositorio.saveAll(lstRucActvEcon);
		}
			
			

		return arquivo;
	}
}
