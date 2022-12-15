package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TabInformExtraJunta;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContatoPessoa;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Pessoa;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.ContatoPessoaRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;


@Service
public class ContatoPessoaServico {

	@Autowired
	private ContatoPessoaRepositorio contatoPessoaDao;

	@Autowired
	TabInformExtraJuntaServico tabInformExtraJuntaService;

	@Autowired
	PessoaServico pessoaService;

	public ContatoPessoa salvarContatoPessoa(ContatoPessoa contatoPessoa) {
		try {
			contatoPessoa = contatoPessoaDao.save(contatoPessoa); 
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " ContatoPessoa [SalvarContatoPessoa] - " + e.getCause().getMessage(), "E");
		}
		return contatoPessoa;
	}

	public void salvarContatoPessoa(Integer intIdRucGeneral, BigDecimal decPessoa, String strDocumento, String strNome) {
		ContatoPessoa contatoPessoa = new ContatoPessoa();
		TabInformExtraJunta tabInformExtraJunta = tabInformExtraJuntaService.obtemTabInformExtraJunta(intIdRucGeneral, strDocumento);

		// Colcoar verificacao de sequencia

		contatoPessoa.setPessoa(decPessoa);
		contatoPessoa.setSequencia(new BigDecimal("1"));
		contatoPessoa.setNome(strNome);
		contatoPessoa.setTelefoneresidencial(
				(tabInformExtraJunta.getTie_ddd_fone1() == null) || (tabInformExtraJunta.getTie_ddd_fone1() == "")
						? tabInformExtraJunta.getTie_fone1()
						: tabInformExtraJunta.getTie_ddd_fone1().concat(" ")
								.concat(tabInformExtraJunta.getTie_fone1()));
		contatoPessoa.setEmail(tabInformExtraJunta.getTie_email());

		salvarContatoPessoa(contatoPessoa);
	}
	private BigDecimal obtemUltimaSequencia(BigDecimal decPessoa) {
		BigDecimal decRet = contatoPessoaDao.findBySequence(decPessoa);
		
		if (decRet == null || decRet.equals("0")) 
			decRet = new BigDecimal("1");
		else
			decRet = decRet. add(new BigDecimal("1"));
		return decRet;
	}

	public void salvarContatoPessoa(Integer intIdRucGeneral) {
		List<TabInformExtraJunta> lstTabInformExtraJunta = tabInformExtraJuntaService.obtemTabInformExtraJuntaRucGeneral(intIdRucGeneral);

		for (Iterator iterator = lstTabInformExtraJunta.iterator(); iterator.hasNext();) {
			ContatoPessoa contatoPessoa = new ContatoPessoa();
			TabInformExtraJunta tabInformExtraJunta = (TabInformExtraJunta) iterator.next();

			List<Pessoa> lstPessoa = pessoaService.obtemPessoa(tabInformExtraJunta.getTie_cpf_cnpj().trim());
			if (lstPessoa.size() > 0) {
				contatoPessoa.setPessoa(lstPessoa.get(0).getDecPessoa());
				//contatoPessoa.setSequencia(new BigDecimal("1")); // Colcoar verificacao de sequencia
				contatoPessoa.setSequencia(obtemUltimaSequencia(lstPessoa.get(0).getDecPessoa())); 
				contatoPessoa.setNome(lstPessoa.get(0).getStrNomePessoa());
				contatoPessoa.setTelefoneresidencial(
						(tabInformExtraJunta.getTie_ddd_fone1() == null) || (tabInformExtraJunta.getTie_ddd_fone1() == "")
								? tabInformExtraJunta.getTie_fone1().trim()
								: tabInformExtraJunta.getTie_ddd_fone1().concat(" ")
										.concat(tabInformExtraJunta.getTie_fone1().trim()));
				contatoPessoa.setEmail(tabInformExtraJunta.getTie_email().trim());
				salvarContatoPessoa(contatoPessoa);
			}
		}
	}
}
