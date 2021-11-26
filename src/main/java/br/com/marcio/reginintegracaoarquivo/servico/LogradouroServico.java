package br.com.marcio.reginintegracaoarquivo.servico;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Logradouro;
import br.com.marcio.reginintegracaoarquivo.repositorio.LogradouroRepositorio;
import br.com.marcio.reginintegracaoarquivo.util.Utilidade;

@Service
public class LogradouroServico {

	@Autowired
	LogradouroRepositorio logradouros;

	public String verificaEnderecoNomeExiste(String strNome) {
		String strMensagem = "";
		try {
			List<Logradouro> pExiste = logradouros.findLogradouroBystrDescricaoAndDecCidade(strNome,
					new BigDecimal("7102"));

			if (pExiste.size() > 0) {
				strMensagem = "Logradouro ja cadastrado";
				System.out.println("Aviso: " + strMensagem);
			}
		} catch (Exception e) {
			Utilidade.geraArquivo(
					Calendar.getInstance().getTime() + " Logradouro [VerificaEndereco] - " + e.getCause().getMessage(),
					"E");
		}

		return strMensagem;
	}

	public Integer obtemLogradouroSequencial() {
		return logradouros.findLogradouroBySequencial();
	}

	public Logradouro salvar(Logradouro logradouro) {
		try {
			logradouro = logradouros.save(logradouro);
		} catch (Exception e) {
			Utilidade.geraArquivo(
					Calendar.getInstance().getTime() + " Logradouro [Salvar] - " + e.getCause().getMessage(), "E");
		}

		return logradouro;
	}

	public List<Logradouro> obtemLogradouro(String strDescricao, BigDecimal decCidade) {
		List<Logradouro> lstRetorno = new ArrayList<>();
		try {
			lstRetorno = logradouros.findLogradouroBystrDescricaoAndDecCidade(strDescricao, decCidade);
		} catch (Exception e) {
			Utilidade.geraArquivo(
					Calendar.getInstance().getTime() + " Logradouro [ObtemLogradouro] - " + e.getCause().getMessage(),
					"E");
		}
		return lstRetorno;
	}

	public Logradouro cadastrarLogradouro(String strTipo, String strNome) {
		Logradouro logradouro = new Logradouro();

		try {
			if (verificaEnderecoNomeExiste(strNome).equals("")) {
				logradouro = new Logradouro();
				logradouro.setDecLogradouro(new BigDecimal(obtemLogradouroSequencial().toString()));
				logradouro.setDecCidade(new BigDecimal("7102"));
				logradouro.setDecTipoLogradouro(new BigDecimal("100"));
				logradouro.setStrDescricao(strTipo.concat(" ").concat(strNome));
				logradouro = salvar(logradouro);
			} else {
				logradouro = obtemLogradouro(strNome, new BigDecimal("7102")).get(0);
			}
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " Logradouro [CadastrarLogradouro] - "
					+ e.getCause().getMessage(), "E");
		}

		return logradouro;
	}
}
