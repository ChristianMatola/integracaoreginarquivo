package br.com.marcio.reginintegracaoarquivo.servico;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Cidade;
import br.com.marcio.reginintegracaoarquivo.repositorio.CidadeRepositorio;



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
		if(strNome.toLowerCase().equals("teresopolis"))
		{
			cidade = obtemCidade(new BigDecimal("7102"));
		}
		else
		{
			cidade = obtemCidade(strNome).get(0);
		}
		return cidade;
	}
}
