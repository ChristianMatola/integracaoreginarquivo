package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ObservacaoCadastro;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.ObservacaoCadastroRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;


@Service
public class ObservacaoCadastroServico {

	@Autowired
	ObservacaoCadastroRepositorio observacaoCadastroRepositorio;
	
	public ObservacaoCadastro salvarObservacaoCadastro(ObservacaoCadastro observacaoCadastro) {
		BigDecimal sequencial = observacaoCadastroRepositorio.findTotalSequenciaObservacaoCadastro(observacaoCadastro.getTipocadastro(), observacaoCadastro.getCadastrogeral());
		observacaoCadastro.setSequencia(sequencial.add(new BigDecimal("1")));
		observacaoCadastro = observacaoCadastroRepositorio.save(observacaoCadastro);
		return observacaoCadastro;
	}
}
