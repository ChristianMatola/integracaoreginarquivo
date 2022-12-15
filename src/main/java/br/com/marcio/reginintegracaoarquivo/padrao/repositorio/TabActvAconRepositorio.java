package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TabActvEcon;

public interface TabActvAconRepositorio extends JpaRepository<TabActvEcon, Integer> {
	List<TabActvEcon> findByIntIdRucGeneral(Integer intIdRucGeneral);
	
	@Query("select a from TabActvEcon as a where TAE_COD_ACTVD = ?1")
	TabActvEcon buscaPorCodigo(String TAE_COD_ACTVD);
	
	@Query("select a from TabActvEcon as a where TAE_COD_ACTVD = ?1")
	TabActvEcon buscaPorProtocolo(String TAE_COD_ACTVD);
	
	@Query("select t from TabActvEcon as t where intIdRucGeneral = ?1 and TAE_COD_ACTVD = ?2")
	TabActvEcon findTabActvEconRugGeneralCodAtividade(Integer idRucGeneral, String strCodAtividade);
	

}
