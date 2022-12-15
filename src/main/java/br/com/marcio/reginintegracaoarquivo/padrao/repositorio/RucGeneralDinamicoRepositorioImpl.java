package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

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

import br.com.marcio.reginintegracaoarquivo.padrao.enumerator.RucGeneralEnum;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.Arquivo;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.padrao.servico.RucGeneralServico;

public class RucGeneralDinamicoRepositorioImpl implements RucGeneralDinamicoRepositorio {

	@PersistenceContext
	private EntityManager entityManager;

	@Autowired
	RucGeneralServico rucGeneralServico;
	
	public Page<RucGeneral> buscaRucGeneralDinamico(List<FiltroPesquisaGeral> lstFiltroPesquisa, Pageable pageable)
			throws ParseException {
		
		Session session = entityManager.unwrap(Session.class);
		session.setProperty("autoClose", true);
		
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<RucGeneral> cq = cb.createQuery (RucGeneral.class);
		Root<RucGeneral> from = cq.from(RucGeneral.class);
		
		Join<RucGeneral, Arquivo> arquivo = from.join("arquivo", JoinType.INNER);
		
		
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
        				strReferenciaTabela.equals("arquivo") ? 
        				arquivo.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome().substring(pesquisa.getStrCampoNome().indexOf(".") + 1, pesquisa.getStrCampoNome().length())).getStrNomeCampo()) :
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo())
        				, 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
        					                                pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("diferente"))
        		predicate.add(cb.notEqual(
        				strReferenciaTabela.equals("arquivo") ? 
        				arquivo.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome().substring(pesquisa.getStrCampoNome().indexOf(".") + 1, pesquisa.getStrCampoNome().length())).getStrNomeCampo()) :
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("maior"))
        		predicate.add(cb.greaterThan(
        				strReferenciaTabela.equals("arquivo") ? 
        				arquivo.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome().substring(pesquisa.getStrCampoNome().indexOf(".") + 1, pesquisa.getStrCampoNome().length())).getStrNomeCampo()) :
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("menor"))
        		predicate.add(cb.lessThan(
        				strReferenciaTabela.equals("arquivo") ? 
        				arquivo.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome().substring(pesquisa.getStrCampoNome().indexOf(".") + 1, pesquisa.getStrCampoNome().length())).getStrNomeCampo()) :
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals(">="))
        		predicate.add(cb.greaterThanOrEqualTo(
        				strReferenciaTabela.equals("arquivo") ? 
        				arquivo.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome().substring(pesquisa.getStrCampoNome().indexOf(".") + 1, pesquisa.getStrCampoNome().length())).getStrNomeCampo()) :
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("<="))
        		predicate.add(cb.greaterThanOrEqualTo(
        				strReferenciaTabela.equals("arquivo") ? 
        				arquivo.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome().substring(pesquisa.getStrCampoNome().indexOf(".") + 1, pesquisa.getStrCampoNome().length())).getStrNomeCampo()) :
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? pesquisa.getStrReferencia() :
                            pesquisa.getStrSelecao()) 
        				));
        	else if (pesquisa.getStrOperador().trim().toLowerCase().equals("contem"))
        		predicate.add(cb.like(
        				strReferenciaTabela.equals("arquivo") ? 
        				arquivo.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome().substring(pesquisa.getStrCampoNome().indexOf(".") + 1, pesquisa.getStrCampoNome().length())).getStrNomeCampo()) :
        				from.get(obtemNomeCampoPesquisa(pesquisa.getStrCampoNome()).getStrNomeCampo()), 
        				((pesquisa.getStrSelecao() == null || pesquisa.getStrSelecao() == "") ? "%" + pesquisa.getStrReferencia() + "%":
                            pesquisa.getStrSelecao()) 
        				));
		}
		
		cq.where(predicate.toArray(new Predicate[0]));

		int totalRegistros = entityManager.createQuery(cq).getResultList().size(); 
		Page<RucGeneral> page = new PageImpl<>(entityManager.createQuery(cq)
	        		                                      .setFirstResult((pageable.getPageNumber() > 0 ? ((pageable.getPageNumber() * (pageable.getPageSize() - 1)) + pageable.getPageNumber()) : 0))
	        		                                      .setMaxResults((totalRegistros <= pageable.getPageSize() ? totalRegistros : pageable.getPageSize()))
	        		                                      .getResultList(), pageable, totalRegistros);
		
        return page;
	}
	
	private RucGeneralEnum obtemNomeCampoPesquisa(String strTexto) {
		for (RucGeneralEnum enumPesquisa : RucGeneralEnum.values()) {
			if (enumPesquisa.getStrNomeCampo().equals(strTexto.trim())) {
				return enumPesquisa;
			}
		}
		return null;
	}
}
