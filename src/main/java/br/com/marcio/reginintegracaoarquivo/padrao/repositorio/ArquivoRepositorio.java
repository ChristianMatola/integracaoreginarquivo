package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Arquivo;

public interface ArquivoRepositorio extends JpaRepository<Arquivo, Integer> {

	Arquivo findByStrMd5Arquivo(String strMd5Arquivo);
	
	@Query("select count(*) from Arquivo as a where strMd5Arquivo = ?1")
	Integer findByStrMd5ArquivoQuantidade(String strMd5Arquivo);
	
	@Query(nativeQuery = true, value = "select integracaoregin.apagaimportacaoregin(?1);")
	String executaExclusaoArquivo(String protocolo);
	
	@Modifying
	@Transactional
	@Query(value="delete from Arquivo as a where a.intIdArquivo = ?1")
	void apagaArquivoId(Integer intIdArquivo);
	
	@Query(value=" select a.* "
			+ "      from integracaoregin.arquivos as a "
			+ " left join integracaoregin.ruc_general as b on(b.id_arquivo = a.id_arquivo) "
			+ "    where a.situacao <> 'E' "
			+ "      and a.dt_inclusao >= '2022-12-01' "
			+ "      and b.id_arquivo is null ",
		   nativeQuery = true)
	Page<Arquivo> obtemArquivoErroImportacao(Pageable pageable);
}
