package br.com.marcio.reginintegracaoarquivo.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.ContatoPessoa;

public interface ContatoPessoaRepositorio extends JpaRepository<ContatoPessoa, BigDecimal>
{

}
