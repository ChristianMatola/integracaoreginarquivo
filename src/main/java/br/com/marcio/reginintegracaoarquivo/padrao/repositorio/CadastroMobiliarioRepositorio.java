package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.CadastroMobiliario;

public interface CadastroMobiliarioRepositorio extends JpaRepository<CadastroMobiliario, BigDecimal> 
{
	@Query("select c from CadastroMobiliario as c where cadastrogeral = ?1")
	CadastroMobiliario findCadastroMobiliarioCodigo(BigDecimal decIdCadastro);
	
}
