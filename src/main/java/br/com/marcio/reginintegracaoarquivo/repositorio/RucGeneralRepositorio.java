package br.com.marcio.reginintegracaoarquivo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.modelo.RucGeneral;

public interface RucGeneralRepositorio extends JpaRepository<RucGeneral, Integer>, RucGeneralDinamicoRepositorio {

	RucGeneral findByIntIdArquivo(Integer intIdArquivo);
	RucGeneral findByRgepraprotocolo(String rgepraprotocolo);
}
