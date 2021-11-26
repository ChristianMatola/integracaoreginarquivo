package br.com.marcio.reginintegracaoarquivo.security.repository;


import br.com.marcio.reginintegracaoarquivo.security.model.Permissao;
import org.springframework.data.jpa.repository.JpaRepository;
public interface  PermissaoRepository extends JpaRepository<Permissao, Integer> {
	
	Permissao findByStrNomePermissao(String strNomePermissao);
	
}
