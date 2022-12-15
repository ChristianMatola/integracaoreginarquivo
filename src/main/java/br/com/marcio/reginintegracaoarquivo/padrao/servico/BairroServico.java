package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Bairro;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.BairroRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.UtilConfiguracao;
import br.com.marcio.reginintegracaoarquivo.padrao.util.Utilidade;


@Service
public class BairroServico {

	@Autowired
	BairroRepositorio bairros;
	
	public String  verificaBairroNomeExiste(String strNome)
	{
		String strMensagem = "";
		List<Bairro> pExiste = bairros.findBairroByStrDescricaoAndDecCidade(strNome, new BigDecimal(UtilConfiguracao.codigoCidade.toString())); 
		
		if (pExiste.size() >0 )
		{
			strMensagem = "Bairro ja cadastrado";
			System.out.println("Aviso: " + strMensagem);
		}
		
		return strMensagem;
	}
	
	public List<Bairro> obtemBairro(String strDescricao, BigDecimal decCidade)
	{
		return bairros.findBairroByStrDescricaoAndDecCidade(strDescricao, decCidade);
	}
	
	public Integer obtemBairroSequencial(Integer intCliente)
	{
		if (intCliente == 1)
			return bairros.findBairroBySequencial();
		else if (intCliente == 2)
			return bairros.findBairroBySequencial_Rb();
		
		return 0;
	}
	
	public Bairro salvar(Bairro bairro)
	{
		try {
			bairro = bairros.save(bairro);
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " Bairro [Salvar] - " + e.getCause().getMessage(), "E");
		}
		return bairro;
	}
	
	public Bairro cadastrarBairro(String strNome, Integer intCliente)
	{
		Bairro bairro = new Bairro();
		try {
			if (verificaBairroNomeExiste(strNome).equals(""))
			{
				bairro.setDecCidade(new BigDecimal(UtilConfiguracao.codigoCidade.toString()));
				bairro.setDecBairro(new BigDecimal(obtemBairroSequencial(intCliente).toString()));
				bairro.setStrDescricao(strNome);
				bairro = salvar(bairro);
			}
			else
			{
				bairro = obtemBairro(strNome, new BigDecimal(UtilConfiguracao.codigoCidade.toString())).get(0); 
			}	
		} catch (Exception e) {
			Utilidade.geraArquivo(Calendar.getInstance().getTime() + " Bairro [CadastrarBairro] - " + e.getCause().getMessage(), "E");
		}
		
		return bairro;
	}
}
