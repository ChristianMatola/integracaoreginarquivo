package br.com.marcio.reginintegracaoarquivo.security.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.security.exceptions.UsuarioPermissaoNaoEncontradoException;
import br.com.marcio.reginintegracaoarquivo.security.model.UsuarioPermissao;
import br.com.marcio.reginintegracaoarquivo.security.repository.UsuarioPermissaoRepository;

@Service
public class PermissaoUsuarioService {
	@Autowired
	UsuarioPermissaoRepository usuarioPermissaoRepo;

	public List<UsuarioPermissao> retUsuarioPermissao(Integer idUsuario)
	{
		List<UsuarioPermissao> lstUsuarioPermissao = usuarioPermissaoRepo.buscaPermissoesIntIdUsuarioPermissao(idUsuario); 
		if(lstUsuarioPermissao == null)
		{
			throw new UsuarioPermissaoNaoEncontradoException("Permissões não encontradas");
		}
		return lstUsuarioPermissao;
	}
}
