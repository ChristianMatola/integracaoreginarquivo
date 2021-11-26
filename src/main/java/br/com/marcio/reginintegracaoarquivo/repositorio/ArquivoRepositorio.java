package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.modelo.Arquivo;

public interface ArquivoRepositorio extends JpaRepository<Arquivo, Integer> {

	Arquivo findByStrMd5Arquivo(String strMd5Arquivo);
	
	@Query("select count(*) from Arquivo as a where strMd5Arquivo = ?1")
	Integer findByStrMd5ArquivoQuantidade(String strMd5Arquivo);
}
