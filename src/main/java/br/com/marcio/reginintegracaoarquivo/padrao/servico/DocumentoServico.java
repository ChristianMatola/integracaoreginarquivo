package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Documento;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.DocumentoRepositorio;


@Service
public class DocumentoServico {
	
	@Autowired
	DocumentoRepositorio documentoRepositorio;
	
	public Documento obtemDocumentoCodigo(BigDecimal decCadastroGeral)
	{
		return documentoRepositorio.obtemCadastroGeralAlvaraCodigo(decCadastroGeral);
	}
}
