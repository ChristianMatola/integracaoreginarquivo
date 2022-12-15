package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucRelatProf;

public interface RucRelatProfRepositorio extends JpaRepository<RucRelatProf, Integer> {
	List<RucRelatProf> findByRrprgepraprotocolo(String rrprgepraprotocolo);
	List<RucRelatProf> findByIntIdRucGeneral(Integer intIdRucGeneral);
	
}
