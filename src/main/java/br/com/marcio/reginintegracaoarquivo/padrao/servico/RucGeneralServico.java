package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Arquivo;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.RucGeneralRepositorio;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;

@Service
public class RucGeneralServico {
	@Autowired
	RucGeneralRepositorio rucGeneralRepositorio;
	
	@Autowired
	CadastroGeralServico cadastroGeralServico;

	private SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

	public RucGeneral salvarRucGeneral(RucGeneral rucGeneral) {
		return rucGeneralRepositorio.save(rucGeneral);
	}
	
	public List<RucGeneral> obtemRucGeneral(){
		return rucGeneralRepositorio.findAll();
	}
	public Page<RucGeneral> obtemRucGeneral(Pageable pageable){
		return rucGeneralRepositorio.findAll(pageable);
	}
	public RucGeneral obtemRucGeneral(Integer intIdRucGeneral) {
		return rucGeneralRepositorio.getOne(intIdRucGeneral);
	}
	public RucGeneral obtemRucGeneral(String strProtocolo) {
		return rucGeneralRepositorio.findByRgepraprotocolo(strProtocolo);
	}
	public RucGeneral obtemRucGeneralArquivo(Integer intIdArquivo) {
		return rucGeneralRepositorio.findByIntIdArquivo(intIdArquivo);
	}
	
	public Page<RucGeneral> obtemRucGeneralTodosPaginado(PageRequest pageRequest){
		return rucGeneralRepositorio.findAll(pageRequest);
	}
	
	public Page<RucGeneral> obtemRucGeneralPaginado(List<FiltroPesquisaGeral> lstFiltroPesquisaGeral, Pageable pageable) throws ParseException {
		return rucGeneralRepositorio.buscaRucGeneralDinamico(lstFiltroPesquisaGeral, pageable);
	}

	public Response preencheRucGeneralResponse(Document doc, Arquivo arquivo) throws ParseException {
		RucGeneral rucGeneral = new RucGeneral();
		Response r = new Response();

		try {

			NodeList dadosLoteNodeList = doc.getElementsByTagName("RUC_GENERAL");

			int intTamanho = dadosLoteNodeList.getLength();

			for (int i = 0; i < intTamanho; i++) {
				String strProtocolo = "";
				Element element = (Element) dadosLoteNodeList.item(i);
				NodeList RGE_PRA_PROTOCOLO = element.getElementsByTagName("RGE_PRA_PROTOCOLO");
				NodeList RGE_RUC = element.getElementsByTagName("RGE_RUC");
				NodeList RGE_TGE_TTIP_REG = element.getElementsByTagName("RGE_TGE_TTIP_REG");
				NodeList RGE_TGE_VTIP_REG = element.getElementsByTagName("RGE_TGE_VTIP_REG");
				NodeList RGE_TGE_TTIP_CTRIB = element.getElementsByTagName("RGE_TGE_TTIP_CTRIB");
				NodeList RGE_TGE_VTIP_CTRIB = element.getElementsByTagName("RGE_TGE_VTIP_CTRIB");
				NodeList RGE_TGE_TTIP_PERS = element.getElementsByTagName("RGE_TGE_TTIP_PERS");
				NodeList RGE_TGE_VTIP_PERS = element.getElementsByTagName("RGE_TGE_VTIP_PERS");
				NodeList RGE_CGC_CPF = element.getElementsByTagName("RGE_CGC_CPF");
				NodeList RGE_TSC_SIT_CAD = element.getElementsByTagName("RGE_TSC_SIT_CAD");
				NodeList RGE_OPT_SIMP = element.getElementsByTagName("RGE_OPT_SIMP");
				NodeList RGE_TGE_TTAMANHO = element.getElementsByTagName("RGE_TGE_TTAMANHO");
				NodeList RGE_TGE_VTAMANHO = element.getElementsByTagName("RGE_TGE_VTAMANHO");
				NodeList RGE_FEC_INI_ACT_EC = element.getElementsByTagName("RGE_FEC_INI_ACT_EC");
				NodeList RGE_FEC_SIT_CAD = element.getElementsByTagName("RGE_FEC_SIT_CAD");
				NodeList RGE_FEC_ACTL = element.getElementsByTagName("RGE_FEC_ACTL");
				NodeList RGE_TGE_TORIG_ACTU = element.getElementsByTagName("RGE_TGE_TORIG_ACTU");
				NodeList RGE_TGE_VORIG_ACTU = element.getElementsByTagName("RGE_TGE_VORIG_ACTU");
				NodeList RGE_TUS_COD_USR = element.getElementsByTagName("RGE_TUS_COD_USR");
				NodeList RGE_TGE_VTIP_INSC = element.getElementsByTagName("RGE_TGE_VTIP_INSC");
				NodeList RGE_NOMB = element.getElementsByTagName("RGE_NOMB");
				NodeList RGE_TAE_COD_ACTVD = element.getElementsByTagName("RGE_TAE_COD_ACTVD");
				NodeList RGE_TUF_COD_UF = element.getElementsByTagName("RGE_TUF_COD_UF");
				NodeList RGE_MOT_BAIXA_RFB = element.getElementsByTagName("RGE_MOT_BAIXA_RFB");

				strProtocolo = RGE_PRA_PROTOCOLO.item(0).getTextContent();

				rucGeneral = new RucGeneral();

				rucGeneral.setRgepraprotocolo(RGE_PRA_PROTOCOLO.item(0).getTextContent());
				rucGeneral.setRge_ruc(RGE_RUC.item(0).getTextContent());
				rucGeneral.setRge_tge_ttip_reg(Integer.parseInt(RGE_TGE_TTIP_REG.item(0).getTextContent()));
				rucGeneral.setRge_tge_vtip_reg(Integer.parseInt(RGE_TGE_VTIP_REG.item(0).getTextContent().trim()));
				rucGeneral.setRge_tge_ttip_ctrib(Integer.parseInt(RGE_TGE_TTIP_CTRIB.item(0).getTextContent()));
				rucGeneral.setRge_tge_vtip_ctrib(Integer.parseInt(RGE_TGE_VTIP_CTRIB.item(0).getTextContent()));
				rucGeneral.setRge_tge_ttip_pers(Integer.parseInt(RGE_TGE_TTIP_PERS.item(0).getTextContent()));
				rucGeneral.setRge_tge_vtip_pers(Integer.parseInt(RGE_TGE_VTIP_PERS.item(0).getTextContent()));
				rucGeneral.setRgecgccpf(RGE_CGC_CPF.item(0).getTextContent());
				rucGeneral.setRge_tsc_sit_cad(Integer.parseInt(
						(RGE_TSC_SIT_CAD.getLength() == 0 | RGE_TSC_SIT_CAD.item(0).getTextContent() == "" ? "0"
								: RGE_TSC_SIT_CAD.item(0).getTextContent())));
				rucGeneral.setRge_opt_simp(RGE_OPT_SIMP.item(0).getTextContent());
				rucGeneral.setRge_tge_ttamanho(Integer.parseInt(RGE_TGE_TTAMANHO.item(0).getTextContent()));
				rucGeneral.setRge_tge_vtamanho(Integer.parseInt(RGE_TGE_VTAMANHO.item(0).getTextContent()));
				rucGeneral.setRge_fec_ini_act_ec(formato
						.parse((RGE_FEC_INI_ACT_EC.getLength() == 0 || RGE_FEC_INI_ACT_EC.item(0).getTextContent() == ""
								? "1900-01-01"
								: RGE_FEC_INI_ACT_EC.item(0).getTextContent().toString().substring(0, 4).concat("-")
										.concat(RGE_FEC_INI_ACT_EC.item(0).getTextContent().toString().substring(4, 6)
												.concat("-").concat(RGE_FEC_INI_ACT_EC.item(0).getTextContent()
														.toString().substring(6, 8))))));
				rucGeneral.setRge_fec_sit_cad(
						formato.parse((RGE_FEC_SIT_CAD.getLength() == 0 | RGE_FEC_SIT_CAD.item(0).getTextContent() == ""
								? "1900-01-01"
								: RGE_FEC_SIT_CAD.item(0).getTextContent().toString().substring(0, 4).concat("-")
										.concat(RGE_FEC_SIT_CAD.item(0).getTextContent().toString().substring(4, 6)
												.concat("-").concat(RGE_FEC_SIT_CAD.item(0).getTextContent().toString()
														.substring(6, 8))))));
				rucGeneral.setRge_fec_actj(
						formato.parse(RGE_FEC_ACTL.item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(RGE_FEC_ACTL.item(0).getTextContent().toString().substring(4, 6).concat("-")
										.concat(RGE_FEC_ACTL.item(0).getTextContent().toString().substring(6, 8)))));
				rucGeneral.setRge_tge_torig_actu(Integer.parseInt(RGE_TGE_TORIG_ACTU.item(0).getTextContent()));
				rucGeneral.setRge_tge_vorig_actu(Integer.parseInt(RGE_TGE_VORIG_ACTU.item(0).getTextContent()));
				rucGeneral.setRge_tus_cod_usr(RGE_TUS_COD_USR.item(0).getTextContent());
				rucGeneral.setRge_tge_vtip_insc(Integer.parseInt(
						(RGE_TGE_VTIP_INSC.getLength() == 0 | RGE_TGE_VTIP_INSC.item(0).getTextContent() == "" ? "0"
								: RGE_TGE_VTIP_INSC.item(0).getTextContent())));
				rucGeneral.setRgenomb(RGE_NOMB.item(0).getTextContent());
				rucGeneral.setRge_tae_cod_actvd(Integer.parseInt(
						(RGE_TAE_COD_ACTVD.getLength() == 0 | RGE_TAE_COD_ACTVD.item(0).getTextContent() == "" ? "0"
								: RGE_TAE_COD_ACTVD.item(0).getTextContent())));
				rucGeneral.setRge_tuf_cod_uf(RGE_TUF_COD_UF.item(0).getTextContent());
				rucGeneral.setRge_mot_baixa_rfb(
						(RGE_MOT_BAIXA_RFB.getLength() == 0 ? "" : RGE_MOT_BAIXA_RFB.item(0).getTextContent()));
				rucGeneral.setStrStatusImportacao("I");
				rucGeneral.setDtaImportacao(new Date());
				rucGeneral.setDtaGravacao(new Date());
				rucGeneral.setIntFuncao(1);
				rucGeneral.setIntIdArquivo(arquivo.getIntIdArquivo());
				BigDecimal decCadastro = cadastroGeralServico.obtemCadastroGeralUnico(rucGeneral.getRgecgccpf().trim()).getCadastrogeral();
				//int xxx = decCadastro.compareTo(new BigDecimal("1"));
				if (decCadastro.compareTo(new BigDecimal("0")) == 0)
					rucGeneral.setDecCadastroGeralAise(null);
				else
					rucGeneral.setDecCadastroGeralAise(
						cadastroGeralServico.obtemCadastroGeralUnico(rucGeneral.getRgecgccpf().trim()).getCadastrogeral());
				
				rucGeneral = salvarRucGeneral(rucGeneral);
			}
			r.setData(arquivo);
			r.setStatus((long) (HttpStatus.OK.value()));
		} catch (Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			arquivo.setStrStatusImportacao(e.getMessage());
			//throw new RucGeneralErroImportacaoException("Seguimento RucGeneral - " + e.getMessage());
			r.setMensagem(e.getMessage());
			r.setStatus((long) (HttpStatus.CONFLICT.value()));
			r.setData(null);
		}
		r.setTimesatamp(System.currentTimeMillis());
		return r;
	}
	
	public Arquivo preencheRucGeneral(Document doc, Arquivo arquivo) throws ParseException {
		RucGeneral rucGeneral = new RucGeneral();

		try {

			NodeList dadosLoteNodeList = doc.getElementsByTagName("RUC_GENERAL");

			int intTamanho = dadosLoteNodeList.getLength();

			for (int i = 0; i < intTamanho; i++) {
				String strProtocolo = "";
				Element element = (Element) dadosLoteNodeList.item(i);
				NodeList RGE_PRA_PROTOCOLO = element.getElementsByTagName("RGE_PRA_PROTOCOLO");
				NodeList RGE_RUC = element.getElementsByTagName("RGE_RUC");
				NodeList RGE_TGE_TTIP_REG = element.getElementsByTagName("RGE_TGE_TTIP_REG");
				NodeList RGE_TGE_VTIP_REG = element.getElementsByTagName("RGE_TGE_VTIP_REG");
				NodeList RGE_TGE_TTIP_CTRIB = element.getElementsByTagName("RGE_TGE_TTIP_CTRIB");
				NodeList RGE_TGE_VTIP_CTRIB = element.getElementsByTagName("RGE_TGE_VTIP_CTRIB");
				NodeList RGE_TGE_TTIP_PERS = element.getElementsByTagName("RGE_TGE_TTIP_PERS");
				NodeList RGE_TGE_VTIP_PERS = element.getElementsByTagName("RGE_TGE_VTIP_PERS");
				NodeList RGE_CGC_CPF = element.getElementsByTagName("RGE_CGC_CPF");
				NodeList RGE_TSC_SIT_CAD = element.getElementsByTagName("RGE_TSC_SIT_CAD");
				NodeList RGE_OPT_SIMP = element.getElementsByTagName("RGE_OPT_SIMP");
				NodeList RGE_TGE_TTAMANHO = element.getElementsByTagName("RGE_TGE_TTAMANHO");
				NodeList RGE_TGE_VTAMANHO = element.getElementsByTagName("RGE_TGE_VTAMANHO");
				NodeList RGE_FEC_INI_ACT_EC = element.getElementsByTagName("RGE_FEC_INI_ACT_EC");
				NodeList RGE_FEC_SIT_CAD = element.getElementsByTagName("RGE_FEC_SIT_CAD");
				NodeList RGE_FEC_ACTL = element.getElementsByTagName("RGE_FEC_ACTL");
				NodeList RGE_TGE_TORIG_ACTU = element.getElementsByTagName("RGE_TGE_TORIG_ACTU");
				NodeList RGE_TGE_VORIG_ACTU = element.getElementsByTagName("RGE_TGE_VORIG_ACTU");
				NodeList RGE_TUS_COD_USR = element.getElementsByTagName("RGE_TUS_COD_USR");
				NodeList RGE_TGE_VTIP_INSC = element.getElementsByTagName("RGE_TGE_VTIP_INSC");
				NodeList RGE_NOMB = element.getElementsByTagName("RGE_NOMB");
				NodeList RGE_TAE_COD_ACTVD = element.getElementsByTagName("RGE_TAE_COD_ACTVD");
				NodeList RGE_TUF_COD_UF = element.getElementsByTagName("RGE_TUF_COD_UF");
				NodeList RGE_MOT_BAIXA_RFB = element.getElementsByTagName("RGE_MOT_BAIXA_RFB");

				strProtocolo = RGE_PRA_PROTOCOLO.item(0).getTextContent();

				rucGeneral = new RucGeneral();

				rucGeneral.setRgepraprotocolo(RGE_PRA_PROTOCOLO.item(0).getTextContent());
				rucGeneral.setRge_ruc(RGE_RUC.item(0).getTextContent());
				rucGeneral.setRge_tge_ttip_reg(Integer.parseInt(RGE_TGE_TTIP_REG.item(0).getTextContent()));
				rucGeneral.setRge_tge_vtip_reg(Integer.parseInt(RGE_TGE_VTIP_REG.item(0).getTextContent().trim()));
				rucGeneral.setRge_tge_ttip_ctrib(Integer.parseInt(RGE_TGE_TTIP_CTRIB.item(0).getTextContent()));
				rucGeneral.setRge_tge_vtip_ctrib(Integer.parseInt(RGE_TGE_VTIP_CTRIB.item(0).getTextContent()));
				rucGeneral.setRge_tge_ttip_pers(Integer.parseInt(RGE_TGE_TTIP_PERS.item(0).getTextContent()));
				rucGeneral.setRge_tge_vtip_pers(Integer.parseInt(RGE_TGE_VTIP_PERS.item(0).getTextContent()));
				rucGeneral.setRgecgccpf(RGE_CGC_CPF.item(0).getTextContent());
				rucGeneral.setRge_tsc_sit_cad(Integer.parseInt(
						(RGE_TSC_SIT_CAD.getLength() == 0 | RGE_TSC_SIT_CAD.item(0).getTextContent() == "" ? "0"
								: RGE_TSC_SIT_CAD.item(0).getTextContent())));
				rucGeneral.setRge_opt_simp(RGE_OPT_SIMP.item(0).getTextContent());
				rucGeneral.setRge_tge_ttamanho(Integer.parseInt(RGE_TGE_TTAMANHO.item(0).getTextContent()));
				rucGeneral.setRge_tge_vtamanho(Integer.parseInt(RGE_TGE_VTAMANHO.item(0).getTextContent()));
				rucGeneral.setRge_fec_ini_act_ec(formato
						.parse((RGE_FEC_INI_ACT_EC.getLength() == 0 || RGE_FEC_INI_ACT_EC.item(0).getTextContent() == ""
								? "1900-01-01"
								: RGE_FEC_INI_ACT_EC.item(0).getTextContent().toString().substring(0, 4).concat("-")
										.concat(RGE_FEC_INI_ACT_EC.item(0).getTextContent().toString().substring(4, 6)
												.concat("-").concat(RGE_FEC_INI_ACT_EC.item(0).getTextContent()
														.toString().substring(6, 8))))));
				rucGeneral.setRge_fec_sit_cad(
						formato.parse((RGE_FEC_SIT_CAD.getLength() == 0 | RGE_FEC_SIT_CAD.item(0).getTextContent() == ""
								? "1900-01-01"
								: RGE_FEC_SIT_CAD.item(0).getTextContent().toString().substring(0, 4).concat("-")
										.concat(RGE_FEC_SIT_CAD.item(0).getTextContent().toString().substring(4, 6)
												.concat("-").concat(RGE_FEC_SIT_CAD.item(0).getTextContent().toString()
														.substring(6, 8))))));
				rucGeneral.setRge_fec_actj(
						formato.parse(RGE_FEC_ACTL.item(0).getTextContent().toString().substring(0, 4).concat("-")
								.concat(RGE_FEC_ACTL.item(0).getTextContent().toString().substring(4, 6).concat("-")
										.concat(RGE_FEC_ACTL.item(0).getTextContent().toString().substring(6, 8)))));
				rucGeneral.setRge_tge_torig_actu(Integer.parseInt(RGE_TGE_TORIG_ACTU.item(0).getTextContent()));
				rucGeneral.setRge_tge_vorig_actu(Integer.parseInt(RGE_TGE_VORIG_ACTU.item(0).getTextContent()));
				rucGeneral.setRge_tus_cod_usr(RGE_TUS_COD_USR.item(0).getTextContent());
				rucGeneral.setRge_tge_vtip_insc(Integer.parseInt(
						(RGE_TGE_VTIP_INSC.getLength() == 0 | RGE_TGE_VTIP_INSC.item(0).getTextContent() == "" ? "0"
								: RGE_TGE_VTIP_INSC.item(0).getTextContent())));
				rucGeneral.setRgenomb(RGE_NOMB.item(0).getTextContent());
				rucGeneral.setRge_tae_cod_actvd(Integer.parseInt(
						(RGE_TAE_COD_ACTVD.getLength() == 0 | RGE_TAE_COD_ACTVD.item(0).getTextContent() == "" ? "0"
								: RGE_TAE_COD_ACTVD.item(0).getTextContent())));
				rucGeneral.setRge_tuf_cod_uf(RGE_TUF_COD_UF.item(0).getTextContent());
				rucGeneral.setRge_mot_baixa_rfb(
						(RGE_MOT_BAIXA_RFB.getLength() == 0 ? "" : RGE_MOT_BAIXA_RFB.item(0).getTextContent()));
				rucGeneral.setStrStatusImportacao("I");
				rucGeneral.setDtaImportacao(new Date());
				rucGeneral.setDtaGravacao(new Date());
				rucGeneral.setIntFuncao(1);
				rucGeneral.setIntIdArquivo(arquivo.getIntIdArquivo());
				BigDecimal decCadastro = cadastroGeralServico.obtemCadastroGeralUnico(rucGeneral.getRgecgccpf().trim()).getCadastrogeral();
				//int xxx = decCadastro.compareTo(new BigDecimal("1"));
				if (decCadastro.compareTo(new BigDecimal("0")) == 0)
					rucGeneral.setDecCadastroGeralAise(null);
				else
					rucGeneral.setDecCadastroGeralAise(
						cadastroGeralServico.obtemCadastroGeralUnico(rucGeneral.getRgecgccpf().trim()).getCadastrogeral());
				
				rucGeneral = salvarRucGeneral(rucGeneral);
				arquivo.setStrStatusImportacao("Arquivo importado com sucesso!");
			}
		} catch (Exception e) {
			/* Colocar um erro aqui - Log para identificar na tela quais erros ocorreram */
			arquivo.setStrStatusImportacao("Seguimento RucGeneral - " + e.getMessage());
			//throw new RucGeneralErroImportacaoException("Seguimento RucGeneral - " + e.getMessage());
		}

		return arquivo;
	}
}
