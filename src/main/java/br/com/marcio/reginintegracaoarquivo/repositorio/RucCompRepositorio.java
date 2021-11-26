package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.RucComp;

public interface RucCompRepositorio extends JpaRepository<RucComp, Integer> {
	RucComp findByIntIdRucGeneral(Integer intIdRucGeneral);
	RucComp findByRcorgepraprotocolo(String rcorgepraprotocolo);

}
