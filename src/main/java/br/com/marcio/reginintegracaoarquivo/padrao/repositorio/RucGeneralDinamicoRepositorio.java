package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.text.ParseException;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;

public interface RucGeneralDinamicoRepositorio {
	Page<RucGeneral> buscaRucGeneralDinamico(List<FiltroPesquisaGeral> lstFiltroPesquisa,  Pageable pageable) throws ParseException;
}
