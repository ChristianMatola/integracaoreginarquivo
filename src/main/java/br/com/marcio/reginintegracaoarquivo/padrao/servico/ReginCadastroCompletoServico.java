package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto.ReginCadastroCompletoDto;

@Service
public class ReginCadastroCompletoServico {
	@Autowired
	RucGeneralServico rucGeneralServico;
	
	@Autowired		
	RucEstabServico rucEstabServico;
	
	@Autowired		
	RucProfServico rucProfServico;
	
	@Autowired		
	TabActvEconServico tabActvEconServico;

	@Autowired		
	PscProtEventoRfbServico pscProtEventoRfbServico;
	
	@Autowired
	RucCompServico rucCompServico;
	
	public ReginCadastroCompletoDto preencheCadastroCompleto(String strProtocolo) {
		ReginCadastroCompletoDto cad = new ReginCadastroCompletoDto();
		
		cad.setRucGeneral(rucGeneralServico.obtemRucGeneral(strProtocolo));
		cad.setRucEstab(rucEstabServico.obtemRucEstab(strProtocolo));
		cad.setRucProf(rucProfServico. obtemRucProf(strProtocolo));
		cad.setTabActvEcon(tabActvEconServico.obtemTabActvAcon(cad.getRucGeneral().getIntIdRucGeneral()));
		cad.setPscProtEventoRfb(pscProtEventoRfbServico.obtemPscProtEventoRfb(strProtocolo));
		cad.setRucComp(rucCompServico.buscaCodigoProtocolo(strProtocolo));
		return cad;
	}
}
