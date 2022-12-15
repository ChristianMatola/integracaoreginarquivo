package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucComp;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TipoEmpresa;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.CadastroGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.CadastroMobiliario;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.CadastroMobiliarioRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;

@Service
public class CadastroMobiliarioServico {

	@Autowired
	private CadastroMobiliarioRepositorio cadastroMobiliarioDao;

	@Autowired
	private TipoContribuinteServico tipoContribuinteService;

	@Autowired
	private TipoPessoaServico tipoPessoaServico;

	@Autowired
	private TipoEmpresaServico tipoEmpresaServico;

	public CadastroMobiliario salvarCadastroMobiliario(CadastroMobiliario cadastroMobiliario) {
		try {
			cadastroMobiliario = cadastroMobiliarioDao.save(cadastroMobiliario);
		} catch (Exception e) {
			System.out.println("Erro::::::::: " + e.getMessage());
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " CadastroMobiliario [salvarCadastroMobiliario] - "
					+ e.getCause().getMessage(), "E");
		}

		return cadastroMobiliario;
	}

	public CadastroMobiliario obtemCadastroMobiliario(BigDecimal decIdCadastro) {
		return cadastroMobiliarioDao.findCadastroMobiliarioCodigo(decIdCadastro);
	}

	public CadastroMobiliario salvarCadastroMobiliario(CadastroGeral cadastroGeral, RucGeneral rucGeneral, BigDecimal bigDecimal, RucComp rucComp) {
		CadastroMobiliario cadVerifica = obtemCadastroMobiliario(cadastroGeral.getCadastrogeral());
		CadastroMobiliario cadastroMobiliario = new CadastroMobiliario();
		try {

			if (cadVerifica == null) {
				Integer tipoContribuinteAise = tipoContribuinteService
						.obtemTipoContribuinte(rucGeneral.getRge_tge_vtip_ctrib()).getIntTipoPessoa();
				Integer tipoPessoaAise = rucGeneral.getRge_tge_vtip_pers();
				String tipoEmpresaRegin = rucGeneral.getRge_tge_vtip_reg() == null ? "0"
						: rucGeneral.getRge_tge_vtip_reg().toString();
				TipoEmpresa tipoEmpresa = tipoEmpresaServico.obtemTipoEmpresa(Integer.parseInt(tipoEmpresaRegin));
				Integer tipoEmpresaAise = (tipoEmpresa == null ? 0 : tipoEmpresa.getIntCodigoNaturezaJuridica());

				cadastroMobiliario = new CadastroMobiliario(
						new BigDecimal("2"),
						cadastroGeral.getCadastrogeral(), // cadastrogeral
						rucGeneral.getRgepraprotocolo().toString(), // juntacomercial
						rucGeneral.getRge_fec_ini_act_ec(), // dataabertura
						new BigDecimal(tipoContribuinteAise.toString()), // pessoamobiliario
						null, // categoriamobiliario
						new BigDecimal(tipoPessoaAise), // classificacaomobiliario
						new BigDecimal(rucComp.getRco_tnc_cod_natur()), // idnaturezajuridica - Alterado 20/09/2022
						new BigDecimal(bigDecimal.toString()), // areaconstruida
						cadastroGeral.getIdkey()
						); 

				cadastroMobiliario = salvarCadastroMobiliario(cadastroMobiliario);
				cadastroMobiliario = obtemCadastroMobiliario(cadastroMobiliario.getCadastrogeral());
				return cadastroMobiliario;
			}
		} catch (Exception e) {
			System.out.println("Erro::::::::: " + e.getMessage());
			Utilidade.geraArquivo(
					Calendar.getInstance().getTime() + " ProcessamentoDados [Salva CadastroMobiliario x] - " + cadastroMobiliario.toString() , "P");
		}
		return null;
	}
	
}
