package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.RucEstab;

public interface RucEstabRepositorio extends JpaRepository<RucEstab, Integer> {
	RucEstab findByResRgePraProtocolo(String resRgePraProtocolo);
	RucEstab findByIntIdRucGeneral(Integer intIdRucGeneral);
}
