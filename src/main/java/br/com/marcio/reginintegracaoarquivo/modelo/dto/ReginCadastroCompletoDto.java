package br.com.marcio.reginintegracaoarquivo.modelo.dto;

import java.util.List;

import br.com.marcio.reginintegracaoarquivo.modelo.PscProtEventoRfb;
import br.com.marcio.reginintegracaoarquivo.modelo.RucComp;
import br.com.marcio.reginintegracaoarquivo.modelo.RucEstab;
import br.com.marcio.reginintegracaoarquivo.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.modelo.RucProf;
import br.com.marcio.reginintegracaoarquivo.modelo.TabActvEcon;
import br.com.marcio.reginintegracaoarquivo.modelo.TabInformExtraJunta;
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
