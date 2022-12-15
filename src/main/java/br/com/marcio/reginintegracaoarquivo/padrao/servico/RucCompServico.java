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
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucComp;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.RucCompRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;
import br.com.marcio.reginintegracaoarquivo.service.exception.RucCompErroImportacaoException;

@Service
public class RucCompServico {
	@Autowired
	RucCompRepositorio rucCompRepositorio;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	private RucComp salvarRucGeneral(RucComp rucComp) {
		return rucCompRepositorio.save(rucComp);
	}
	public RucComp obtemRucComp(Integer idRucGeneral)
	{
		return rucCompRepositorio.findByIntIdRucGeneral(idRucGeneral);
	}
	
	public RucComp buscaCodigoProtocolo(String strProtocolo)
	{
		return rucCompRepositorio.findByRcorgepraprotocolo(strProtocolo);
	}
	public Arquivo preencheRucComp(Document doc, Integer intIdRucGeneral, Arquivo arquivo, String strProtocolo) {

		RucComp rucComp = new RucComp();
		try {

			NodeList dadosLoteNodeList = doc.getElementsByTagName("RUC_COMP");

	        int intTamanho = dadosLoteNodeList.getLength();
	        for (int i = 0; i < intTamanho; i++) 
	        {
	            Element eElement = (Element) dadosLoteNodeList.item(i);
	            rucComp = new RucComp(); 
	            
	            //private Integer intIdRucProf;
	            //private Integer intIdRucGeneral_RucProf;
	            rucComp.setRcorgepraprotocolo(eElement.getElementsByTagName("Rco_rge_pra_protocolo".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_fec_const_nasc(
	            		formato
						.parse((eElement.getElementsByTagName("RCO_FEC_CONST_NASC").getLength() == 0 || eElement.getElementsByTagName("RCO_FEC_CONST_NASC").item(0).getTextContent() == ""
						? "1900-01-01"
						: eElement.getElementsByTagName("RCO_FEC_CONST_NASC").item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(eElement.getElementsByTagName("RCO_FEC_CONST_NASC").item(0).getTextContent().toString().substring(4, 6)
										.concat("-").concat(eElement.getElementsByTagName("RCO_FEC_CONST_NASC").item(0).getTextContent()
												.toString().substring(6, 8))))));
           
	            rucComp.setRco_num_reg_merc(eElement.getElementsByTagName("Rco_num_reg_merc".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_fec_reg_merc(
	            		formato
						.parse((eElement.getElementsByTagName("RCO_FEC_REG_MERC").getLength() == 0 || eElement.getElementsByTagName("RCO_FEC_REG_MERC").item(0).getTextContent() == ""
						? "1900-01-01"
						: eElement.getElementsByTagName("RCO_FEC_REG_MERC").item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(eElement.getElementsByTagName("RCO_FEC_REG_MERC").item(0).getTextContent().toString().substring(4, 6)
										.concat("-").concat(eElement.getElementsByTagName("RCO_FEC_REG_MERC").item(0).getTextContent()
												.toString().substring(6, 8))))));
	            rucComp.setRco_tge_vtip_doc(
	                                    Integer.parseInt(
	                                            (eElement.getElementsByTagName("RCO_TGE_VTIP_DOC").getLength() == 0 | eElement.getElementsByTagName("RCO_TGE_VTIP_DOC").item(0).getTextContent() == "" 
	                                            ? "0" 
	                                            : eElement.getElementsByTagName("RCO_TGE_VTIP_DOC".toUpperCase()).item(0).getTextContent())));  

	            rucComp.setRco_tnc_cod_natur(eElement.getElementsByTagName("Rco_tnc_cod_natur".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_fec_incorp(
	            		formato
						.parse((eElement.getElementsByTagName("RCO_FEC_INCORP").getLength() == 0 || eElement.getElementsByTagName("RCO_FEC_REG_MERC").item(0).getTextContent() == ""
						? "1900-01-01"
						: eElement.getElementsByTagName("RCO_FEC_INCORP").item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(eElement.getElementsByTagName("RCO_FEC_INCORP").item(0).getTextContent().toString().substring(4, 6)
										.concat("-").concat(eElement.getElementsByTagName("RCO_FEC_INCORP").item(0).getTextContent()
												.toString().substring(6, 8))))));
	            		
	            rucComp.setRco_val_cap_soc(new BigDecimal(
	                                           (eElement.getElementsByTagName("Rco_val_cap_soc".toUpperCase()).getLength() == 0 | eElement.getElementsByTagName("Rco_val_cap_soc".toUpperCase()).item(0).getTextContent() == "" 
	                                           ? "0"
	                                           : eElement.getElementsByTagName("Rco_val_cap_soc".toUpperCase()).item(0).getTextContent())).divide(new BigDecimal("100")));
	                    
	            rucComp.setRco_nume(eElement.getElementsByTagName("Rco_nume".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_tge_vpais(
	                                    Integer.parseInt(
	                                            (eElement.getElementsByTagName("Rco_tge_vpais".toUpperCase()).getLength() == 0 | eElement.getElementsByTagName("Rco_tge_vpais".toUpperCase()).item(0).getTextContent() == "" 
	                                            ? "0" 
	                                            : eElement.getElementsByTagName("Rco_tge_vpais".toUpperCase()).item(0).getTextContent())));  

	            rucComp.setRco_tus_cod_usr(eElement.getElementsByTagName("Rco_tus_cod_usr".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_ident_comp(eElement.getElementsByTagName("Rco_ident_comp".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_ttl_tip_logradoro(
	                                            ((eElement.getElementsByTagName("Rco_ttl_tip_logradoro".toUpperCase()).getLength() == 0 || (eElement.getElementsByTagName("Rco_ttl_tip_logradoro".toUpperCase()).getLength() > 0) & eElement.getElementsByTagName("Rco_tge_vpais".toUpperCase()).item(0).getTextContent().equals(""))) 
	                                            ? "" 
	                                            : eElement.getElementsByTagName("Rco_ttl_tip_logradoro".toUpperCase()).item(0).getTextContent());
	            
	            rucComp.setRco_direccion(eElement.getElementsByTagName("Rco_direccion".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_urbanizacion(eElement.getElementsByTagName("Rco_urbanizacion".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_tes_cod_estado(eElement.getElementsByTagName("Rco_tes_cod_estado".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_zona_postal(eElement.getElementsByTagName("Rco_zona_postal".toUpperCase()).item(0).getTextContent());
	            rucComp.setRco_tmu_cod_mun(
	                                    Integer.parseInt(
	                                            (eElement.getElementsByTagName("Rco_tmu_cod_mun".toUpperCase()).getLength() == 0 | eElement.getElementsByTagName("Rco_tmu_cod_mun".toUpperCase()).item(0).getTextContent() == "" 
	                                            ? "0" 
	                                            : eElement.getElementsByTagName("Rco_tmu_cod_mun".toUpperCase()).item(0).getTextContent())));  
	            rucComp.setIntIdRucGeneral(intIdRucGeneral);
			}
		} catch (

		Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			//throw new RucCompErroImportacaoException("Seguimento RucComp - " + e.getMessage());
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " preencheRucComp - [" + strProtocolo + "]" + e.getMessage(), "E");
			arquivo.setStrStatusImportacao("Seguimento RucComp - " + e.getMessage());
		}
		if (rucComp != null ) {
			rucCompRepositorio.save(rucComp);
		}
			

		return arquivo;
	}
}
