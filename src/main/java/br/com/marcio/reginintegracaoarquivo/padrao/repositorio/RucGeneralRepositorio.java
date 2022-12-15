package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;

public interface RucGeneralRepositorio extends JpaRepository<RucGeneral, Integer>, RucGeneralDinamicoRepositorio {

	RucGeneral findByIntIdArquivo(Integer intIdArquivo);
	RucGeneral findByRgepraprotocolo(String rgepraprotocolo);
}
