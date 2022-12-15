package br.com.marcio.reginintegracaoarquivo.security.repository;

import java.text.ParseException;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;

public interface UsuarioDinamicoRepositorio {
	Page<Usuario> buscaUsuarioDinamico(List<FiltroPesquisaGeral> lstFiltroPesquisa,  Pageable pageable) throws ParseException;
}
