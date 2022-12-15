package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucProf;

public interface RucProfRepositorio extends JpaRepository<RucProf, Integer> {
	List<RucProf> findByRprrgepraprotocolo(String rprrgepraprotocolo);
	List<RucProf> findByIntIdRucGeneral(Integer intIdRucGeneral);

	
	@Query("select r from RucProf as r where r.intIdRucGeneral = ?1 and RPR_CGC_CPF_SECD = ?2")
	RucProf obtemRucProf(Integer intIdRucGeneral, String RPR_CGC_CPF_SECD);
	
	RucProf findByIntIdRucProf(Integer intIdRucProf);
}
