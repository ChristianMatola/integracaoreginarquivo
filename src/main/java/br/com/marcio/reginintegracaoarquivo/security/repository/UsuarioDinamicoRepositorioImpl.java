package br.com.marcio.reginintegracaoarquivo.security.repository;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.RucGeneralServico;
import br.com.marcio.reginintegracaoarquivo.security.enumerator.UsuarioEnum;
import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;

public class UsuarioDinamicoRepositorioImpl implements UsuarioDinamicoRepositorio {

	@PersistenceContext
	private EntityManager entityManager;

	@Autowired
	RucGeneralServico rucGeneralServico;
	
	public Page<Usuario> buscaUsuarioDinamico(List<FiltroPesquisaGeral> lstFiltroPesquisa, Pageable pageable)
			throws ParseException {
		
		Session session = entityManager.unwrap(Session.class);
		session.setProperty("autoClose", true);
		
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Usuario> cq = cb.createQuery (Usuario.class);
		Root<Usuario> from = cq.from(Usuario.class);
		 
		List<Predicate> predicate = new ArrayList<>();
		String strReferenciaSort = pageable.getSort().toList().get(0).toString().split(":")[0].trim();
		for (int i = 0; i < lstFiltroPesquisa.size(); i++) 
		{
			FiltroPesquisaGeral pesquisa = lstFiltroPesquisa.get(i);
			String strReferenciaTabela = "";
			if (pesquisa.getStrCampoNome().contains(".")) {
				strReferenciaTabela = pesquisa.getStrCampoNome().substring(0, pesquisa.getStrCampoNome().indexOf(".")); 
			}
			
        	if (pesquisa.getStrOperador().trim().toLowerCase().equals("igual"))
        		predicate.add(cb.equal(
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo())
        				, 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
        					                                pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("diferente"))
        		predicate.add(cb.notEqual(
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("maior"))
        		predicate.add(cb.greaterThan(
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("menor"))
        		predicate.add(cb.lessThan(
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals(">="))
        		predicate.add(cb.greaterThanOrEqualTo(
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("<="))
        		predicate.add(cb.greaterThanOrEqualTo(
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("contem"))
        		predicate.add(cb.like(
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? "%" + pesquisa.getStrReferencia() + "%":
                            pesquisa.getStrSelecao()) 
        				));
		}
		
		cq.where(predicate.toArray(new Predicate[0]));

		int totalRegistros = entityManager.createQuery(cq).getResultList().size(); 
		Page<Usuario> page = new PageImpl<>(entityManager.createQuery(cq)
	        		                                      .setFirstResult((pageable.getPageNumber() > 0 ? ((pageable.getPageNumber() * (pageable.getPageSize() - 1)) + pageable.getPageNumber()) : 0))
	        		                                      .setMaxResults((totalRegistros <= pageable.getPageSize() ? totalRegistros : pageable.getPageSize()))
	        		                                      .getResultList(), pageable, totalRegistros);
		
        return page;
	}
	
	private UsuarioEnum obtemNomeCampoPesquisa(String strTexto) {
		for (UsuarioEnum enumPesquisa : UsuarioEnum.values()) {
			if (enumPesquisa.getStrNomeCampo().equals(strTexto.trim())) {
				return enumPesquisa;
			}
		}
		return null;
	}
}
