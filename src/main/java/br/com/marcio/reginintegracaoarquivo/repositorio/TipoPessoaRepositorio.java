package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.TipoPessoa;


public interface TipoPessoaRepositorio extends JpaRepository<TipoPessoa, Integer> {

	TipoPessoa findTipoPessoaByIntIdTipoPessoa(Integer IntIdTipoPessoa);
}
