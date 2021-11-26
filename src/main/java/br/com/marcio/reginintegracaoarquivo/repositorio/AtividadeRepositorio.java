package br.com.marcio.reginintegracaoarquivo.repositorio;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Atividade;

public interface AtividadeRepositorio extends JpaRepository<Atividade, BigDecimal>{
	
	Atividade findByDecAtividade(BigDecimal decAtividade);

}
