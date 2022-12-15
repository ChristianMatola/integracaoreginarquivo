package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Cidade;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.CidadeRepositorio;
import br.com.marcio.reginintegracaoarquivo.padrao.util.UtilConfiguracao;



@Service
public class CidadeServico {

	@Autowired
	CidadeRepositorio cidadeRepositorio;
	
	public Cidade salvaCidade(Cidade cidade)
	{
		return cidadeRepositorio.save(cidade); 
				
	}
	
	public List<Cidade> obtemCidade(String strNome)
	{
		return cidadeRepositorio.findCidadeByStrDescricao(strNome);
	}

	public Cidade obtemCidade(BigDecimal decIdCodigo)
	{
		return cidadeRepositorio.findCidadeByDecCidade(decIdCodigo);
	}
	
	public Cidade obtemCidadeCadastro(String strNome)
	{
		Cidade cidade = new Cidade();
		if(strNome.toLowerCase().equals("teresopolis") ||
		   strNome.toLowerCase().equals("rio bonito"))
		{
			cidade = obtemCidade(new BigDecimal(UtilConfiguracao.codigoCidade.toString()));
		}
		else
		{
			cidade = obtemCidade(strNome).get(0);
		}
		return cidade;
	}
}
