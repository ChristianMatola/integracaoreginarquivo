package br.com.marcio.reginintegracaoarquivo.security.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.security.dto.AutoridadeDto;
import br.com.marcio.reginintegracaoarquivo.security.exceptions.UsuarioPermissaoNaoEncontradoException;
import br.com.marcio.reginintegracaoarquivo.security.model.UsuarioPermissao;
import br.com.marcio.reginintegracaoarquivo.security.repository.PermissaoRepository;
import br.com.marcio.reginintegracaoarquivo.security.repository.UsuarioPermissaoRepository;

@Service
public class UsuarioPermissaoService {
	
	@Autowired
	private UsuarioPermissaoRepository usuariosPermissoes;

	@Autowired
	private PermissaoRepository permissoes;
	
	public List<UsuarioPermissao> retUsuarioPermissao()
	{
		List<UsuarioPermissao> lstUsuarioPermissao = usuariosPermissoes.findAll();
		if (lstUsuarioPermissao == null)
		{
			throw new UsuarioPermissaoNaoEncontradoException("Permissões não encontradas");
		}
		return lstUsuarioPermissao;
	}
	
	public List<UsuarioPermissao> retUsuarioPermissao(Integer intIdUsuario)
	{
		List<UsuarioPermissao> lstUsuarioPermissao = usuariosPermissoes.buscaPermissoesIntIdUsuarioPermissao(intIdUsuario);
		if (lstUsuarioPermissao == null)
		{
			throw new UsuarioPermissaoNaoEncontradoException("Permissões não encontradas");
		}
		return lstUsuarioPermissao;
	}
	
	
	public UsuarioPermissao retUsuarioPermissao(Integer intIdUsuario, String strNomePermissao)
	{
		return usuariosPermissoes.buscaPermissoesIntIdUsuarioNomePermissao(intIdUsuario, strNomePermissao);
	}
		
	public UsuarioPermissao salvar(UsuarioPermissao usuarioPermissao)
	{
		return usuariosPermissoes.save(usuarioPermissao);
	}
	public List<UsuarioPermissao> salvar(List<UsuarioPermissao> lstUsuarioPermissao)
	{
		return usuariosPermissoes.saveAll(lstUsuarioPermissao);
	}
	
	public void salvar(List<String> lstPermissao, Integer intIdUsuario)
	{
		for (int i = 0; i < lstPermissao.size(); i++) {
			
		}
		
		List<Integer> lstPermissaoCodigo = new ArrayList<>();
		if(lstPermissao != null)
		{
			int i = 0;
			for(String idPermiteStr : lstPermissao)
			{
				UsuarioPermissao usuarioPermissao = retUsuarioPermissao(intIdUsuario, idPermiteStr);
				if (usuarioPermissao == null)
				{	usuarioPermissao = new UsuarioPermissao();
					usuarioPermissao.setIntIdUsuarioPermissao(intIdUsuario);
					usuarioPermissao.setIntIdPermissaoPermissao(permissoes.findByStrNomePermissao(lstPermissao.get(i)).getIntIdPermissao());
					usuarioPermissao = usuariosPermissoes.save(usuarioPermissao);
				}
				lstPermissaoCodigo.add(usuarioPermissao.getIntIdPermissaoPermissao());
				i++;
				
			}
			if(lstPermissao.size() == 0)
				usuariosPermissoes.apagaPermissaoIdUsuario(intIdUsuario);
			else
				usuariosPermissoes.deletePermissoesNotIn(intIdUsuario, lstPermissaoCodigo);
		}
	}
	
	/*Auxiliares*/
	public List<String> convertePermissaoAutoridade(List<UsuarioPermissao> lstUsuarioPermissao)
	{
		List<String> lstRetorno = new ArrayList<>();
		
		for (int i = 0; i < lstUsuarioPermissao.size() ; i++) {
			lstRetorno.add(lstUsuarioPermissao.get(i).getPermissao().getStrNomePermissao());
		}
		return  lstRetorno;
	}
}
