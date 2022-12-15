package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TabInformExtraJunta;

public interface TabInformExtraJuntaRepositorio extends JpaRepository<TabInformExtraJunta, Integer> {
	TabInformExtraJunta findByTieprotocolo(String tieprotocolo);
	List<TabInformExtraJunta> findByIntIdRucGeneral(Integer intIdRucGeneral);
	
	@Query("select t from TabInformExtraJunta as t where intIdRucGeneral = ?1")
	List<TabInformExtraJunta> findTabInformExtraJuntaRucGeneral(Integer intIdRucGeneral);
	
	@Query("select t from TabInformExtraJunta as t where intIdRucGeneral = ?1 and trim(TIE_CPF_CNPJ) = trim(?2)")
	TabInformExtraJunta findTabInformExtraJuntaIndividual(Integer intIdRucGeneral, String strDocumento);
}
