package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucEstab;

public interface RucEstabRepositorio extends JpaRepository<RucEstab, Integer> {
	RucEstab findByResRgePraProtocolo(String resRgePraProtocolo);
	RucEstab findByIntIdRucGeneral(Integer intIdRucGeneral);
}
