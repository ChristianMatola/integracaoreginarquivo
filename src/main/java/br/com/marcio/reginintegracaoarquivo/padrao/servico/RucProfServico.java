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
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucProf;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.RucProfRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;

@Service
public class RucProfServico {
	@Autowired
	RucProfRepositorio rucProfRepositorio;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	public List<RucProf> obtemRucProf(){
		return rucProfRepositorio.findAll();
	}
	
	
	public RucProf obtemRucProf(Integer intRucGeneral, String strRpr_cgc_cpf_secd) {
		return rucProfRepositorio.obtemRucProf(intRucGeneral, strRpr_cgc_cpf_secd.trim());
	}

	public List<RucProf> obtemRucProf(Integer intRucGeneral) {
		return rucProfRepositorio.findByIntIdRucGeneral(intRucGeneral);
	}
	
	public List<RucProf> obtemRucProf(String strProtocolo) {
		return rucProfRepositorio.findByRprrgepraprotocolo(strProtocolo);
	}
	
	
	private RucProf salvarRucProf(RucProf rucProf) {
		return rucProfRepositorio.save(rucProf);
	}

	public Arquivo preencheRucProf(Document doc, Integer intIdRucGeneral, Arquivo arquivo, String strProtocolo)  {

		List<RucProf> lstRucProf = new ArrayList<>();
		try {

			NodeList dadosLoteNodeList = doc.getElementsByTagName("RUC_PROF");
			int intTamanho = dadosLoteNodeList.getLength();
			for (int i = 0; i < intTamanho; i++) {
				Element eElement = (Element) dadosLoteNodeList.item(i);
				RucProf rucProf = new RucProf();

				rucProf.setRprrgepraprotocolo(
						eElement.getElementsByTagName("RPR_RGE_PRA_PROTOCOLO").item(0).getTextContent());
				rucProf.setRpr_fec_const_nasc(formato
						.parse((eElement.getElementsByTagName("RPR_FEC_CONST_NASC").getLength() == 0 || eElement.getElementsByTagName("RPR_FEC_CONST_NASC").item(0).getTextContent() == ""
						? "1900-01-01"
						: eElement.getElementsByTagName("RPR_FEC_CONST_NASC").item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(eElement.getElementsByTagName("RPR_FEC_CONST_NASC").item(0).getTextContent().toString().substring(4, 6)
										.concat("-").concat(eElement.getElementsByTagName("RPR_FEC_CONST_NASC").item(0).getTextContent()
												.toString().substring(6, 8))))));
				rucProf.setRpr_num_reg_merc(eElement.getElementsByTagName("RPR_NUM_REG_MERC").item(0).getTextContent());
				/*No layout esta escrito que não esta sendo usado
				 * rucProf.setRpr_fec_reg_merc(formato
						.parse((eElement.getElementsByTagName("RPR_FEC_REG_MERC").getLength() == 0 || eElement.getElementsByTagName("RPR_FEC_CONST_NASC").item(0).getTextContent() == ""
						? "1900-01-01"
						: eElement.getElementsByTagName("RPR_FEC_REG_MERC").item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(eElement.getElementsByTagName("RPR_FEC_REG_MERC").item(0).getTextContent().toString().substring(4, 6)
										.concat("-").concat(eElement.getElementsByTagName("RPR_FEC_REG_MERC").item(0).getTextContent()
												.toString().substring(6, 8))))));*/
				rucProf.setRpr_tge_ttip_doc(
						Integer.parseInt((eElement.getElementsByTagName("RPR_TGE_TTIP_DOC").getLength() == 0
								| eElement.getElementsByTagName("RPR_TGE_TTIP_DOC").item(0).getTextContent() == "" ? "0"
										: eElement.getElementsByTagName("RPR_TGE_TTIP_DOC").item(0).getTextContent())));

				rucProf.setRpr_tge_vtip_doc(
						Integer.parseInt((eElement.getElementsByTagName("RPR_TGE_VTIP_DOC").getLength() == 0
								| eElement.getElementsByTagName("RPR_TGE_VTIP_DOC").item(0).getTextContent() == "" ? "0"
										: eElement.getElementsByTagName("RPR_TGE_VTIP_DOC").item(0).getTextContent())));

				rucProf.setRpr_num_doc_ident(
						eElement.getElementsByTagName("RPR_NUM_DOC_IDENT").item(0).getTextContent());
				rucProf.setRpr_fec_emi_doc_id(formato
						.parse((eElement.getElementsByTagName("RPR_FEC_EMI_DOC_ID").getLength() == 0 || eElement.getElementsByTagName("RPR_FEC_EMI_DOC_ID").item(0).getTextContent() == ""
						? "1900-01-01"
						: eElement.getElementsByTagName("RPR_FEC_EMI_DOC_ID").item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(eElement.getElementsByTagName("RPR_FEC_EMI_DOC_ID").item(0).getTextContent().toString().substring(4, 6)
										.concat("-").concat(eElement.getElementsByTagName("RPR_FEC_EMI_DOC_ID").item(0).getTextContent()
												.toString().substring(6, 8))))));

				rucProf.setRpr_sexo(Integer.parseInt((eElement.getElementsByTagName("RPR_SEXO").getLength() == 0
						| eElement.getElementsByTagName("RPR_SEXO").item(0).getTextContent() == "" ? "0"
								: eElement.getElementsByTagName("RPR_SEXO").item(0).getTextContent())));

				rucProf.setRpr_nume(eElement.getElementsByTagName("RPR_NUME").item(0).getTextContent());
				rucProf.setRpr_caja_po(eElement.getElementsByTagName("RPR_CAJA_PO").item(0).getTextContent());
				rucProf.setRpr_zona_caja_po(eElement.getElementsByTagName("RPR_ZONA_CAJA_PO").item(0).getTextContent());
				rucProf.setRpr_tge_tpais(
						Integer.parseInt((eElement.getElementsByTagName("RPR_TGE_TPAIS").getLength() == 0
								| eElement.getElementsByTagName("RPR_TGE_TPAIS").item(0).getTextContent() == "" ? "0"
										: eElement.getElementsByTagName("RPR_TGE_TPAIS").item(0).getTextContent())));

				rucProf.setRpr_tge_vpais(
						Integer.parseInt((eElement.getElementsByTagName("RPR_TGE_VPAIS").getLength() == 0
								| eElement.getElementsByTagName("RPR_TGE_VPAIS").item(0).getTextContent() == "" ? "0"
										: eElement.getElementsByTagName("RPR_TGE_VPAIS").item(0).getTextContent())));

				rucProf.setRpr_emis_doc_ident(
						eElement.getElementsByTagName("RPR_EMIS_DOC_IDENT").item(0).getTextContent());
				rucProf.setRpr_ident_comp(eElement.getElementsByTagName("RPR_IDENT_COMP").item(0).getTextContent());
				rucProf.setRpr_refer(eElement.getElementsByTagName("RPR_REFER").item(0).getTextContent());
				rucProf.setRpr_ttl_tip_logradouro(
						eElement.getElementsByTagName("RPR_TTL_TIP_LOGRADORO").item(0).getTextContent());
				rucProf.setRpr_direccion(eElement.getElementsByTagName("RPR_DIRECCION").item(0).getTextContent());
				rucProf.setRpr_urbanizacion(eElement.getElementsByTagName("RPR_URBANIZACION").item(0).getTextContent());
				rucProf.setRpr_tes_cod_estado(
						eElement.getElementsByTagName("RPR_TES_COD_ESTADO").item(0).getTextContent());
				rucProf.setRpr_zona_postal(eElement.getElementsByTagName("RPR_ZONA_POSTAL").item(0).getTextContent());
				rucProf.setRpr_tmu_cod_mun(
						Integer.parseInt((eElement.getElementsByTagName("RPR_TMU_COD_MUN").getLength() == 0
								| eElement.getElementsByTagName("RPR_TMU_COD_MUN").item(0).getTextContent() == "" ? "0"
										: eElement.getElementsByTagName("RPR_TMU_COD_MUN").item(0).getTextContent())));

				rucProf.setRpr_cgc_cpf_secd(eElement.getElementsByTagName("RPR_CGC_CPF_SECD").item(0).getTextContent());
				rucProf.setRpr_tge_ttip_pers(
						Integer.parseInt((eElement.getElementsByTagName("RPR_TGE_TTIP_PERS").getLength() == 0
								| eElement.getElementsByTagName("RPR_TGE_TTIP_PERS").item(0).getTextContent() == ""
										? "0"
										: eElement.getElementsByTagName("RPR_TGE_TTIP_PERS").item(0)
												.getTextContent())));

				rucProf.setRpr_uf_emis(eElement.getElementsByTagName("RPR_UF_EMIS").item(0).getTextContent());
				rucProf.setRpr_tge_vtip_pers(
						Integer.parseInt((eElement.getElementsByTagName("RPR_TGE_VTIP_PERS").getLength() == 0
								| eElement.getElementsByTagName("RPR_TGE_VTIP_PERS").item(0).getTextContent() == ""
										? "0"
										: eElement.getElementsByTagName("RPR_TGE_VTIP_PERS").item(0)
												.getTextContent())));

				rucProf.setRpr_nomb(eElement.getElementsByTagName("RPR_NOMB").item(0).getTextContent());
				/*
				 * rucProf.setRpr_ddd_tel( Integer.parseInt(
				 * (eElement.getElementsByTagName("RPR_DDD_TEL").getLength() == 0 |
				 * eElement.getElementsByTagName("RPR_DDD_TEL").item(0).getTextContent() == "" ?
				 * "0" :
				 * eElement.getElementsByTagName("RPR_DDD_TEL").item(0).getTextContent())));
				 */
				// rucProf.setRpr_num_tel(eElement.getElementsByTagName("RPR_NUM_TEL").item(0).getTextContent());
				rucProf.setRpr_cnpj_vacio("");//eElement.getElementsByTagName("RPR_CNPJ_VACIO").item(0).getTextContent());
				/*
				 * rucProf.setRpr_nacionalidade( Integer.parseInt(
				 * (eElement.getElementsByTagName("RPR_NACIONALIDADE").getLength() == 0 |
				 * eElement.getElementsByTagName("RPR_NACIONALIDADE").item(0).getTextContent()
				 * == "" ? "0" :
				 * eElement.getElementsByTagName("RPR_NACIONALIDADE").item(0).getTextContent()))
				 * );
				 */
				rucProf.setRpr_desc_municipio(
						
						
						(eElement.getElementsByTagName("RPR_DESC_MUNICIPIO").getLength() == 0
						| eElement.getElementsByTagName("RPR_DESC_MUNICIPIO").item(0).getTextContent() == "" ? ""
								: eElement.getElementsByTagName("RPR_DESC_MUNICIPIO").item(0).getTextContent()));
						
						
						//eElement.getElementsByTagName("RPR_DESC_MUNICIPIO").item(0).getTextContent());
				rucProf.setRpr_origem_endereco(0);/*Integer.parseInt((eElement.getElementsByTagName("RPR_ORIGEM_ENDERECO").getLength() == 0
						| eElement.getElementsByTagName("RPR_ORIGEM_ENDERECO").item(0).getTextContent() == "" ? "0"
								: eElement.getElementsByTagName("RPR_ORIGEM_ENDERECO").item(0).getTextContent())));
				// rucProf.setRpr_emancipacao(eElement.getElementsByTagName("RPR_EMANCIPACAO").item(0).getTextContent());*/
				rucProf.setIntIdRucGeneral(intIdRucGeneral);

				lstRucProf.add(rucProf);
			}

		} catch (Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			arquivo.setStrStatusImportacao("Importacao Arquivo - preencheRucRelatProf - " + e.getMessage());
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " preencheRucProf - [" + strProtocolo + "]" + e.getMessage(), "E");
			//throw new RucProfErroImportacaoException("Seguimento RucProf - " + e.getMessage());
		}
		
		if(lstRucProf.size() > 0) {
			rucProfRepositorio.saveAll(lstRucProf);
		}

		return arquivo;
	}
}
