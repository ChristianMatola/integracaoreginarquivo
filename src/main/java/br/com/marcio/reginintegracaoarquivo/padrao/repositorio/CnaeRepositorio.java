package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Cnae;

public interface CnaeRepositorio extends JpaRepository<Cnae, BigDecimal>
{
	Cnae findByCodigo(String codigo);
}
