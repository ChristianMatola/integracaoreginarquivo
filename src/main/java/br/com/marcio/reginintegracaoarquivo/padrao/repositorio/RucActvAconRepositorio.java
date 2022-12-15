package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucActvEcon;

public interface RucActvAconRepositorio extends JpaRepository<RucActvEcon, Integer> {
	
	@Query("select rae from RucActvEcon as rae where intIdRucGeneral = ?1 order by RAE_CALIF_ACTV")
	List<RucActvEcon> buscarIntIdRucGeneral(Integer intIdRucGeneral); 
	
	@Query("select rae from RucActvEcon as rae where raeRgePraProtocolo = ?1 order by RAE_CALIF_ACTV")
	List<RucActvEcon> buscarProtocolo(String strProtocolo); 
	
	@Query("select rae from RucActvEcon as rae where intIdRucGeneral = ?1 and RAE_TAE_COD_ACTVD = ?2 ")
	RucActvEcon findRucActvEconRucGeneralCodAtividade(Integer intIdRucGeneral, String strCodAtividade);
}
