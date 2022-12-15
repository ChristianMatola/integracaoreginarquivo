package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Cnae;

public interface CnaeRepositorio extends JpaRepository<Cnae, Long>
{
	Cnae findByCodigo(String codigo);
}
