package br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto;

import java.util.List;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.PscProtEventoRfb;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucComp;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucProf;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TabActvEcon;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TabInformExtraJunta;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @EqualsAndHashCode
public class ReginCadastroCompletoDto {

	private RucGeneral rucGeneral;
	private RucEstab rucEstab;
	private List<RucProf> rucProf;
	private List<TabActvEcon> tabActvEcon;
	private List<PscProtEventoRfb> pscProtEventoRfb;
	private List<TabInformExtraJunta> tabInformExtraJunta; 
	private RucComp rucComp;
	
}
