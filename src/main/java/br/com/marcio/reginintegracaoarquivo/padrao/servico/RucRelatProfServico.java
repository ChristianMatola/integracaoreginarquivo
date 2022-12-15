package br.com.marcio.reginintegracaoarquivo.padrao.servico;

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
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucRelatProf;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.RucRelatProfRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;

@Service
public class RucRelatProfServico {
	@Autowired
	RucRelatProfRepositorio rucRelatProfRepositorio;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	private RucRelatProf salvarRucGeneral(RucRelatProf rucRelatProf) {
		return rucRelatProfRepositorio.save(rucRelatProf);
	}
	
	public List<RucRelatProf> obtemRucRelatProf(String strProtocolo) {
		return rucRelatProfRepositorio.findByRrprgepraprotocolo(strProtocolo);
	}

	public List<RucRelatProf> obtemRucRelatProf(Integer intRucGeneral) {
		return rucRelatProfRepositorio.findByIntIdRucGeneral(intRucGeneral);
	}

	public Arquivo preencheRucRelatProf(Document doc, Integer intIdRucGeneral, Arquivo arquivo, String strProtocolo) throws ParseException {

		List<RucRelatProf> lstRucRelatProf = new ArrayList<RucRelatProf>();
					
		NodeList dadosLoteNodeList = doc.getElementsByTagName("RUC_RELAT_PROF");

		int intTamanho = dadosLoteNodeList.getLength();
		for (int i = 0; i < intTamanho; i++) {
			try {
				Element eElement = (Element) dadosLoteNodeList.item(i);
				RucRelatProf rucRelatProf = new RucRelatProf();
				Element element = (Element) dadosLoteNodeList.item(i);
				NodeList RRP_RGE_PRA_PROTOCOLO = element.getElementsByTagName("RRP_RGE_PRA_PROTOCOLO");
				NodeList RRP_CGC_CPF_SECD = element.getElementsByTagName("RRP_CGC_CPF_SECD");
				NodeList RRP_TGE_VTIP_RELAC = element.getElementsByTagName("RRP_TGE_VTIP_RELAC");
				NodeList RRP_FEC_INIC_PART = element.getElementsByTagName("RRP_FEC_INIC_PART");
				NodeList RRP_FEC_FIN_PART = element.getElementsByTagName("RRP_FEC_FIN_PART");
				NodeList RRP_CRC_CTDR = element.getElementsByTagName("RRP_CRC_CTDR");
				NodeList RRP_UF_CRC_CTDR = element.getElementsByTagName("RRP_UF_CRC_CTDR");
				NodeList RRP_UBIC_LIBR_FISC = element.getElementsByTagName("RRP_UBIC_LIBR_FISC");
				NodeList RRP_TGE_VSIT_EMPL = element.getElementsByTagName("RRP_TGE_VSIT_EMPL");
				NodeList RRP_FEC_ACTL = element.getElementsByTagName("RRP_FEC_ACTL");
				NodeList RRP_PORC_PART = element.getElementsByTagName("RRP_PORC_PART");
				NodeList RRP_PORC_CAP_VOTA = element.getElementsByTagName("RRP_PORC_CAP_VOTA");
				NodeList RRP_TIP_DOC = element.getElementsByTagName("RRP_TIP_DOC");
				NodeList RRP_TGE_VCOD_QUAL = element.getElementsByTagName("RRP_TGE_VCOD_QUAL");
				NodeList RRP_CEDU_PROF = element.getElementsByTagName("RRP_CEDU_PROF");
				NodeList RRP_DESC_DOC = element.getElementsByTagName("RRP_DESC_DOC");
				NodeList RRP_TUS_COD_USR = element.getElementsByTagName("RRP_TUS_COD_USR");
				NodeList RRP_CNPJ_VACIO = element.getElementsByTagName("RRP_CNPJ_VACIO");
				
				rucRelatProf.setRrprgepraprotocolo(RRP_RGE_PRA_PROTOCOLO.item(0).getTextContent());
				rucRelatProf.setRrp_cgc_cpf_secd(RRP_CGC_CPF_SECD.item(0).getTextContent());
				rucRelatProf.setRrp_tge_vtip_relac(Integer.parseInt(
						(RRP_TGE_VTIP_RELAC.getLength() == 0 | RRP_TGE_VTIP_RELAC.item(0).getTextContent() == "" ? "0"
								: RRP_TGE_VTIP_RELAC.item(0).getTextContent())));
				
				rucRelatProf.setRrp_fec_inic_part(formato
						.parse((RRP_FEC_INIC_PART.getLength() == 0 | RRP_FEC_INIC_PART.item(0).getTextContent() == ""
								? "1900-01-01"
										: RRP_FEC_INIC_PART.item(0).getTextContent().toString().substring(0, 4).concat("-")
										.concat(RRP_FEC_INIC_PART.item(0).getTextContent().toString().substring(4, 6)
												.concat("-").concat(RRP_FEC_INIC_PART.item(0).getTextContent()
														.toString().substring(6, 8))))));
				
				rucRelatProf.setRrp_fec_fin_part(formato
						.parse((RRP_FEC_FIN_PART.getLength() == 0 | RRP_FEC_FIN_PART.item(0).getTextContent() == ""
							? "1900-01-01"
									: RRP_FEC_FIN_PART.item(0).getTextContent().toString().substring(0, 4).concat("-")
									.concat(RRP_FEC_FIN_PART.item(0).getTextContent().toString().substring(4, 6)
												.concat("-").concat(RRP_FEC_FIN_PART.item(0).getTextContent().toString()
														.substring(6, 8))))));
				rucRelatProf.setRrp_crc_ctdr(RRP_CRC_CTDR.item(0).getTextContent());
				rucRelatProf.setRrp_uf_crc_ctdr(RRP_UF_CRC_CTDR.item(0).getTextContent());
				rucRelatProf.setRrp_ubic_libr_fisc(Integer.parseInt(
						(RRP_UBIC_LIBR_FISC.getLength() == 0 | RRP_UBIC_LIBR_FISC.item(0).getTextContent() == "" ? "0"
								: RRP_UBIC_LIBR_FISC.item(0).getTextContent())));
				
				rucRelatProf.setRrp_tge_vsit_empl(Integer.parseInt(
						(RRP_TGE_VSIT_EMPL.getLength() == 0 | RRP_TGE_VSIT_EMPL.item(0).getTextContent() == "" ? "0"
								: RRP_TGE_VSIT_EMPL.item(0).getTextContent())));
				
				rucRelatProf.setRrp_fec_actl(formato.parse(
						(RRP_FEC_ACTL.getLength() == 0 | RRP_FEC_ACTL.item(0).getTextContent() == "" ? "1900-01-01"
								: RRP_FEC_ACTL.item(0).getTextContent().toString().substring(0, 4).concat("-")
										.concat(RRP_FEC_ACTL.item(0).getTextContent().toString().substring(4, 6)
												.concat("-").concat(RRP_FEC_ACTL.item(0).getTextContent().toString()
														.substring(6, 8))))));
				rucRelatProf.setRrp_porc_part(Integer
						.parseInt((RRP_PORC_PART.getLength() == 0 | RRP_PORC_PART.item(0).getTextContent() == "" ? "0"
								: RRP_PORC_PART.item(0).getTextContent())));
				
				rucRelatProf.setRrp_porc_cap_vota(Integer.parseInt(
						(RRP_PORC_CAP_VOTA.getLength() == 0 | RRP_PORC_CAP_VOTA.item(0).getTextContent() == "" ? "0"
								: RRP_PORC_CAP_VOTA.item(0).getTextContent())));
				rucRelatProf.setRrp_tip_doc(Integer
						.parseInt((RRP_TIP_DOC.getLength() == 0 | RRP_TIP_DOC.item(0).getTextContent() == "" ? "0"
								: RRP_TIP_DOC.item(0).getTextContent())));
				
				rucRelatProf.setRrp_tge_vcod_qual(Integer.parseInt(
						(RRP_TGE_VCOD_QUAL.getLength() == 0 | RRP_TGE_VCOD_QUAL.item(0).getTextContent() == "" ? "0"
								: RRP_TGE_VCOD_QUAL.item(0).getTextContent())));
				
				rucRelatProf.setRrp_cedu_prof(RRP_CEDU_PROF.item(0).getTextContent());
				rucRelatProf.setRrp_desc_doc(RRP_DESC_DOC.item(0).getTextContent());
				rucRelatProf.setRrp_tus_cod_usr(RRP_TUS_COD_USR.item(0).getTextContent());
				rucRelatProf.setRrp_cnpj_vacio(RRP_CNPJ_VACIO.item(0).getTextContent());
				rucRelatProf.setIntIdRucGeneral(intIdRucGeneral);
				
				lstRucRelatProf.add(rucRelatProf);
			} 
			catch (Exception e) {
				arquivo.setStrStatusImportacao("Seguimento RucRelatProf - " + e.getMessage());
				Utilidade.geraArquivo(Calendar.getInstance().getTime() + " preencheRucRelatProf - [" + strProtocolo + "]" + e.getMessage(), "E");
				/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
					//throw new RucRelatProfErroImportacaoException("Seguimento RucRelatProf - " + e.getMessage());
			}
		}
			
		if(lstRucRelatProf.size()>0)
		{
			rucRelatProfRepositorio.saveAll(lstRucRelatProf);
		}

		return arquivo;
	}
}
