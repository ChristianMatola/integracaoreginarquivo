package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucComp;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.CadastroMobiliario;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContratoSocial;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.ContratoSocialRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;


@Service
public class ContratoSocialServico {
	
	@Autowired
	private ContratoSocialRepositorio contratoSocialDao;
	
	@Autowired
	RucCompServico rucCompService;
	
	@Autowired
	CadastroMobiliarioServico cadastroMobiliarioService;
	
	public ContratoSocial salvarContratoSocial(ContratoSocial contratoSocial)
	{
		try {
			contratoSocial = contratoSocialDao.save(contratoSocial); 
			contratoSocial = contratoSocialDao.findContratoSocialSeq(
					contratoSocial.getTipocadastro(), 
					contratoSocial.getCadastrogeral(), 
					contratoSocial.getSequencia());
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ContratoSocial [SalvarContratoSocial #1] - " + e.getCause().getMessage(), "E");
			System.out.println(Calendar.getInstance().getTime() + " ContratoSocial [SalvarContratoSocial #1] - " + e.getCause().getMessage());
		}
		return contratoSocial;
	}
	
	public ContratoSocial obtemContratoSocial(BigDecimal tipocadastro, BigDecimal cadastrogeral, BigDecimal sequencial){

		ContratoSocial contratoSocial = new ContratoSocial();
		
		contratoSocial  = contratoSocialDao.findContratoSocialSeq(tipocadastro, cadastrogeral, sequencial);
		
		return contratoSocial;
	}
	
	
	public ContratoSocial obtemContratoSocial(BigDecimal idCadastroGeral)
	{
		return contratoSocialDao.findContratoSocialCadastroGeral(idCadastroGeral);
	}

	public ContratoSocial salvarContratoSocial(BigDecimal decIdCadastroGeral, Integer intIdRucGeneral)
	{
		RucComp rucComp = rucCompService.obtemRucComp(intIdRucGeneral);
		
		//CadastroMobiliario cm = cadastroMobiliarioService.obtemCadastroMobiliario(decIdCadastroGeral);
		
		ContratoSocial contratoSocial = new ContratoSocial();
		
		try {
			contratoSocial.setTipocadastro(new BigDecimal("2"));
			contratoSocial.setUsuario("REGIN");
			contratoSocial.setCadastrogeral(decIdCadastroGeral); 
			contratoSocial.setSequencia(new BigDecimal("1"));
			contratoSocial.setCapitalsocial((rucComp.getRco_val_cap_soc()==null ? new BigDecimal("1") : rucComp.getRco_val_cap_soc()/*.divide(new BigDecimal("100"))*/));
			contratoSocial.setTribcadastromobiliario_idkey(cadastroMobiliarioService.obtemCadastroMobiliario(decIdCadastroGeral).getTribcadastrogeral_idkey());
			contratoSocial.setIdkey(contratoSocialDao.findContratoSocialIdkey());
			contratoSocial = salvarContratoSocial(contratoSocial);
			
		} catch (Exception e) {
			System.out.println(Calendar.getInstance().getTime() + " ContratoSocial [SalvarContratoSocial #2] - " + e.getCause().getMessage());
		}
	    
	    return contratoSocial; 
	}
	
	public ContratoSocial salvarContratoSocialAlteraCaptalSocial(BigDecimal decIdCadastroGeral, Integer intIdRucGeneral)
	{
		RucComp rucComp = rucCompService.obtemRucComp(intIdRucGeneral);
		
		//CadastroMobiliario cm = cadastroMobiliarioService.obtemCadastroMobiliario(decIdCadastroGeral);
		ContratoSocial contratoSocial = new ContratoSocial();
		try {
			contratoSocial = obtemContratoSocial(decIdCadastroGeral);
			contratoSocial.setCapitalsocial((rucComp.getRco_val_cap_soc()==null ? new BigDecimal("1") : rucComp.getRco_val_cap_soc()/*.divide(new BigDecimal("100"))*/));
			contratoSocial = salvarContratoSocial(contratoSocial); 
			
		} catch (Exception e) {
			System.out.println(Calendar.getInstance().getTime() + " ContratoSocial [SalvarContratoSocial #3] - " + e.getCause().getMessage());
			// TODO: handle exception
		}

	    return contratoSocial;
	    
	}
	
	public ContratoSocial salvarContratoSocial(BigDecimal decIdCadastroGereal, Integer intIdRucGeneral, String strTextoAlteracao)
	{
		RucComp rucComp = rucCompService.obtemRucComp(intIdRucGeneral);
		
		//CadastroMobiliario cm = cadastroMobiliarioService.obtemCadastroMobiliario(decIdCadastroGereal);
		
		ContratoSocial contratoSocial = new ContratoSocial();
		try {
			contratoSocial.setTipocadastro(new BigDecimal("2"));
			contratoSocial.setUsuario("REGIN");
			contratoSocial.setObservacaodescricaoalteracao(strTextoAlteracao);
			contratoSocial.setCadastrogeral(decIdCadastroGereal); 
			contratoSocial.setSequencia(new BigDecimal("1"));
			contratoSocial.setCapitalsocial((rucComp.getRco_val_cap_soc()==null ? new BigDecimal("1") : rucComp.getRco_val_cap_soc()/*.divide(new BigDecimal("10"))*/));
			contratoSocial.setTribcadastromobiliario_idkey(cadastroMobiliarioService.obtemCadastroMobiliario(decIdCadastroGereal).getTribcadastrogeral_idkey());
			contratoSocial.setIdkey(contratoSocialDao.findContratoSocialIdkey());
			contratoSocial = salvarContratoSocial(contratoSocial); 
		} catch (Exception e) {
			System.out.println(Calendar.getInstance().getTime() + " ContratoSocial [SalvarContratoSocial #4] - " + e.getCause().getMessage());
		}
		
	    return contratoSocial;
	}
}
