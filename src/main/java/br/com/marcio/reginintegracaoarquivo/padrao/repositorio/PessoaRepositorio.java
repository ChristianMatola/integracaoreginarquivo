package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Pessoa;

public interface PessoaRepositorio extends JpaRepository<Pessoa, BigDecimal>
{

	List<Pessoa> findByStrCnpjCpf(String strCnpjCpf);
	
	@Query("select p from Pessoa as p where trim(strCnpjCpf) = ?1")
	List<Pessoa> findCPFCNPJ(String strCnpjCpf);
	
	@Query(value="select nextval('aise.s90pessoa')", nativeQuery=true)
	Integer findPessoaBySequencial();
	
	@Query(value="select p.*"
			+ "    from aise.pessoa as p "
			+ " inner join aise.tribcadastrogeral as c on(c.pessoa = p.pessoa)"
			+ " where c.cadastrogeral = ?1 and c.tipocadastro = 2", nativeQuery=true)
	Pessoa findPessoaByCadastrogeral(BigDecimal cadastrogeral);
	
	@Query(value="select max(p.decPessoa) from Pessoa p")
	BigDecimal  findPessoaMaximo();
	
	@Query("select p from Pessoa as p where decPessoa = ?1")
	Pessoa findPessoaCodigo(BigDecimal decPessoa);
}
