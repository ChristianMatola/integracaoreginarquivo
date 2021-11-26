package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.Cnae;

public interface CnaeRepositorio extends JpaRepository<Cnae, Long>
{
	Cnae findByCodigo(String codigo);
}
