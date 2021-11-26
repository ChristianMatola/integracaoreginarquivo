package br.com.marcio.reginintegracaoarquivo.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.PscProtEventoRfb;

public interface PscProtEventoRfbRepositorio extends JpaRepository<PscProtEventoRfb, Integer> {
	List<PscProtEventoRfb> findByPevproprotocolo(String pevproprotocolo);
	List<PscProtEventoRfb> findByIntIdRucgeneral(Integer intIdRucGeneral);
}
