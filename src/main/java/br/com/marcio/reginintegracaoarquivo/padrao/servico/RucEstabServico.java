package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Arquivo;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.RucEstabRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;

@Service
public class RucEstabServico {
	@Autowired
	RucEstabRepositorio rucEstabRepositorio;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	public List<RucEstab> obtemRucEstab(){
		return rucEstabRepositorio.findAll();
	}
	
	public RucEstab obtemRucEstab(String strProtocolo) {
		return rucEstabRepositorio.findByResRgePraProtocolo(strProtocolo);
	}

	public RucEstab obtemRucEstab(Integer intRucGeneral) {
		return rucEstabRepositorio.findByIntIdRucGeneral(intRucGeneral);
	}
	
	private RucEstab salvarRucEstab(RucEstab rucEstab) {
		return rucEstabRepositorio.save(rucEstab);
	}

	public Arquivo preencheRucEstab(Document doc, Integer intIdRucGeneral, Arquivo arquivo, String strProtocolo) {

		RucEstab rucEstab = new RucEstab();
		try {

			NodeList dadosLoteNodeList = doc.getElementsByTagName("RUC_ESTAB");

			int intTamanho = dadosLoteNodeList.getLength();
			for (int i = 0; i < intTamanho; i++) {
				Element eElement = (Element) dadosLoteNodeList.item(i);
				rucEstab = new RucEstab();

				rucEstab.setResRgePraProtocolo(
						eElement.getElementsByTagName("RES_RGE_PRA_PROTOCOLO").item(0).getTextContent());
				rucEstab.setRes_ide_estab(
						Integer.parseInt((eElement.getElementsByTagName("RES_IDE_ESTAB").getLength() == 0
								| eElement.getElementsByTagName("RES_IDE_ESTAB").item(0).getTextContent() == "" ? "0"
										: eElement.getElementsByTagName("RES_IDE_ESTAB").item(0).getTextContent())));

				rucEstab.setRes_tip_estab(
						Integer.parseInt((eElement.getElementsByTagName("RES_TIP_ESTAB").getLength() == 0
								| eElement.getElementsByTagName("RES_TIP_ESTAB").item(0).getTextContent() == "" ? "0"
										: eElement.getElementsByTagName("RES_TIP_ESTAB").item(0).getTextContent())));

				rucEstab.setRes_tge_vtip_reg(
						Integer.parseInt((eElement.getElementsByTagName("RES_TGE_VTIP_REG").getLength() == 0
								| eElement.getElementsByTagName("RES_TGE_VTIP_REG").item(0).getTextContent() == "" ? "0"
										: eElement.getElementsByTagName("RES_TGE_VTIP_REG").item(0).getTextContent())));

				rucEstab.setRes_tge_vcond_uso(
						Integer.parseInt((eElement.getElementsByTagName("RES_TGE_VCOND_USO").getLength() == 0
								| eElement.getElementsByTagName("RES_TGE_VCOND_USO").item(0).getTextContent() == ""
										? "0"
										: eElement.getElementsByTagName("RES_TGE_VCOND_USO").item(0)
												.getTextContent())));
//String xxx = eElement.getElementsByTagName("RES_AREA").item(0).getTextContent();
				rucEstab.setRes_area(new BigDecimal((eElement.getElementsByTagName("RES_AREA").getLength() == 0
						|| (eElement.getElementsByTagName("RES_AREA").getLength() > 0
								& eElement.getElementsByTagName("RES_AREA").item(0).getTextContent().equals("")) ? "0"
										: eElement.getElementsByTagName("RES_AREA").item(0).getTextContent()))
												/*.divide(new BigDecimal("10"))*/);

				rucEstab.setRes_tge_vuni_medid(
						Integer.parseInt((eElement.getElementsByTagName("RES_TGE_VUNI_MEDID").getLength() == 0
								|| (eElement.getElementsByTagName("RES_TGE_VUNI_MEDID").getLength() > 0 & eElement
										.getElementsByTagName("RES_TGE_VUNI_MEDID").item(0).getTextContent().equals(""))
												? "0"
												: eElement.getElementsByTagName("RES_TGE_VUNI_MEDID").item(0)
														.getTextContent())));

				rucEstab.setRes_nume(eElement.getElementsByTagName("RES_NUME").item(0).getTextContent());
				rucEstab.setRes_tus_cod_usr(eElement.getElementsByTagName("RES_TUS_COD_USR").item(0).getTextContent());
				rucEstab.setRes_nom_estab(eElement.getElementsByTagName("RES_NOM_ESTAB").item(0).getTextContent());
				rucEstab.setRes_ident_comp(eElement.getElementsByTagName("RES_IDENT_COMP").item(0).getTextContent());
				rucEstab.setRes_ttl_tip_logradouro(
						eElement.getElementsByTagName("RES_TTL_TIP_LOGRADORO").item(0).getTextContent());
				rucEstab.setRes_direccion(eElement.getElementsByTagName("RES_DIRECCION").item(0).getTextContent());
				rucEstab.setRes_urbanizacion(
						eElement.getElementsByTagName("RES_URBANIZACION").item(0).getTextContent());
				rucEstab.setRes_tes_cid_estado(
						eElement.getElementsByTagName("RES_TES_COD_ESTADO").item(0).getTextContent());
				rucEstab.setRes_zona_postal(eElement.getElementsByTagName("RES_ZONA_POSTAL").item(0).getTextContent());
				rucEstab.setRes_tmu_cod_mun(Integer.parseInt((eElement.getElementsByTagName("RES_TMU_COD_MUN")
						.getLength() == 0
						|| (eElement.getElementsByTagName("RES_TMU_COD_MUN").getLength() > 0
								& eElement.getElementsByTagName("RES_TMU_COD_MUN").item(0).getTextContent().equals(""))
										? "0"
										: eElement.getElementsByTagName("RES_TMU_COD_MUN").item(0).getTextContent())));

				rucEstab.setRes_cnpj_sede((eElement.getElementsByTagName("RES_CNPJ_SEDE").getLength() == 0
						|| (eElement.getElementsByTagName("RES_CNPJ_SEDE").getLength() > 0
								& eElement.getElementsByTagName("RES_CNPJ_SEDE").item(0).getTextContent().equals(""))
										? ""
										: eElement.getElementsByTagName("RES_CNPJ_SEDE").item(0).getTextContent()));
				
				rucEstab.setIntIdRucGeneral(intIdRucGeneral);

			}
		} catch (

		Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			//throw new RucEstabErroImportacaoException("Seguimento RucEstab - " + e.getMessage());
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " preencheRucEstab - [" + strProtocolo + "]" + e.getMessage(), "E");
			arquivo.setStrStatusImportacao("Seguimento RucEstab - " + e.getMessage());
		}
		if (rucEstab != null) {
			rucEstabRepositorio.save(rucEstab);
		}

		return arquivo;
	}
}
