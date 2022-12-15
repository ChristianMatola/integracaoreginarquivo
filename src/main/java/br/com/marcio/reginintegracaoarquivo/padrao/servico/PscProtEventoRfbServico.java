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
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.PscProtEventoRfb;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucActvEcon;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.PscProtEventoRfbRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.RucActvAconRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;

@Service
public class PscProtEventoRfbServico {
	@Autowired
	PscProtEventoRfbRepositorio pscProtEventoRfbRepositorio;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	public List<PscProtEventoRfb> obtemPscProtEventoRfb(String pevproprotocolo)
	{
		return pscProtEventoRfbRepositorio.findByPevproprotocolo(pevproprotocolo);
	}
	public List<PscProtEventoRfb> obtemPscProtEventoRfb(Integer intIdRucgeneral)
	{
		return pscProtEventoRfbRepositorio.findByIntIdRucgeneral(intIdRucgeneral);
	}
	
	private PscProtEventoRfb salvarPscProtEventoRfb(PscProtEventoRfb pscProtEventoRfb) {
		return pscProtEventoRfbRepositorio.save(pscProtEventoRfb);
	}

	public Arquivo preenchePscProtEventoRfb(Document doc, Integer intIdRucGeneral, Arquivo arquivo, String strProtocolo) throws ParseException {

		List<PscProtEventoRfb> lstPscProtEventoRfb = new ArrayList<PscProtEventoRfb>();
		try {
			
	        NodeList dadosLoteNodeList = doc.getElementsByTagName("PSC_PROT_EVENTO_RFB");

	        int intTamanho = dadosLoteNodeList.getLength();
	        for (int i = 0; i < intTamanho; i++) 
	        {
	            Element eElement = (Element) dadosLoteNodeList.item(i);
	            PscProtEventoRfb pscProtEventoRfb = new PscProtEventoRfb(); 
	            
	            pscProtEventoRfb.setPevproprotocolo(eElement.getElementsByTagName("PEV_PRO_PROTOCOLO".toUpperCase()).item(0).getTextContent());
	            pscProtEventoRfb.setPev_cod_evento(Integer.parseInt(eElement.getElementsByTagName("PEV_COD_EVENTO".toUpperCase()).item(0).getTextContent()));
	            pscProtEventoRfb.setPev_nome_evento(eElement.getElementsByTagName("PEV_NOME_EVENTO".toUpperCase()).item(0).getTextContent());
	            pscProtEventoRfb.setIntIdRucgeneral(intIdRucGeneral);
	            lstPscProtEventoRfb.add(pscProtEventoRfb);
	        }
		} catch (

		Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			//throw new RucActvEconErroImportacaoException("Seguimento RucActvEcon - " + e.getMessage());
			arquivo.setStrStatusImportacao("Seguimento PscProtEventoRfb - " + e.getMessage());
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " preenchePscProtEventoRfb - [" + strProtocolo + "]" + e.getMessage(), "E");
		}
		if (lstPscProtEventoRfb.size() > 0) {
			pscProtEventoRfbRepositorio.saveAll(lstPscProtEventoRfb);
		}
			
			

		return arquivo;
	}
}
