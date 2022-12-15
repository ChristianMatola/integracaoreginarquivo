package br.com.marcio.reginintegracaoarquivo.security.service;


import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucGeneral;
import br.com.marcio.reginintegracaoarquivo.security.dto.UsuarioListaDto;
import br.com.marcio.reginintegracaoarquivo.security.exceptions.UsuarioLoginExistenteException;
import br.com.marcio.reginintegracaoarquivo.security.exceptions.UsuarioNaoEncontradoException;
import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;
import br.com.marcio.reginintegracaoarquivo.security.repository.UsuarioRepository;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;

@Service
public class UsuarioService {
	@Autowired
	UsuarioRepository usuarios;

	public List<Usuario> getUsuario()
	{
		return usuarios.findAll();
	}
	
	public Usuario getUsuario(Integer intIdUsuario)
	{
		return usuarios.findByIntIdUsuario(intIdUsuario);
	}
	
	public Usuario getUsuario(String strLoginUsuario)
	{
		Usuario usuario = new Usuario();
		try {
			usuario = usuarios.findByStrLoginUsuario(strLoginUsuario);
		} catch (EmptyResultDataAccessException e) {
			throw new UsuarioNaoEncontradoException("Usuário/Senha inválida, verifique!");
		}
		return usuario;
	}	
	
	public Page<Usuario> getUsuarioTodosPaginado(PageRequest pageRequest){
		return usuarios.findAll(pageRequest);
	}
	
	public Page<Usuario> getUsuarioPaginado(List<FiltroPesquisaGeral> lstFiltroPesquisaGeral, Pageable pageable) throws ParseException {
		return usuarios.buscaUsuarioDinamico(lstFiltroPesquisaGeral, pageable);
	}
	
	public Response salvarUsuario(Usuario usuario, String strOperacao)
	{		
		Usuario usrExiste = new Usuario();
		
		Response r = new Response();
		r.setTitulo("Dados do Usuário");
		r.setTimesatamp(System.currentTimeMillis());
		r.setStatus(200l);
		
		try {
			usuario.setStrNomeUsuario(usuario.getStrNomeUsuario().toUpperCase());
			usuario.setStrLoginUsuario(usuario.getStrLoginUsuario().trim());
			if (usuario.getIntIdUsuario() == null) {
				usuario.setStrSenhaUsuario(new BCryptPasswordEncoder().encode(usuario.getStrSenhaUsuario()));
				usrExiste = getUsuario(usuario.getStrLoginUsuario().trim());
				if (usrExiste == null) {
					usuario = usuarios.save(usuario);
					r.setData(usuario);
					r.setMensagem("Usuário salvo com sucesso.");
				}
				else {
					r.setData(null);
					r.setMensagem("Login (" + usuario.getStrLoginUsuario() + ") já existe, verifique!");
					r.setStatus(401l);
				}
			}
			else {
				usuario.setStrSenhaUsuario(usuarios.findByStrLoginUsuario(usuario.getStrLoginUsuario()).getStrSenhaUsuario());
				usuario = usuarios.save(usuario);
				r.setData(usuario);
				r.setMensagem("Usuário salvo com sucesso.");
			}
		} 
		catch (Exception e) {
			//usrExiste = usuarios.findByStrLoginUsuario(usuario.getStrLoginUsuario());
			if (( usrExiste != null))
				throw new UsuarioLoginExistenteException("Login (" + usuario.getStrLoginUsuario() + ") já existe, verifique!");
		}
			
		return r;
	}
	public Response salvarUsuarioSenhaNova(Usuario usuario)
	{		
		Usuario usrExiste = new Usuario();
		
		Response r = new Response();
		r.setTitulo("Dados do Usuário");
		r.setTimesatamp(System.currentTimeMillis());
		r.setStatus(200l);
		
		try {
			usuario.setStrNomeUsuario(usuario.getStrNomeUsuario().toUpperCase());
			usuario.setStrSenhaUsuario(new BCryptPasswordEncoder().encode(usuario.getStrSenhaUsuario()));
			usuario.setStrLoginUsuario(usuario.getStrLoginUsuario().trim());
			usuario = usuarios.save(usuario);
			r.setData(usuario);
			r.setMensagem("Usuário salvo com sucesso.");
		} 
		catch (Exception e) {
			r.setStatus(500l);
			r.setMensagem(e.getMessage());
		}
		
		return r;
	}
	
	public void apagarUsuario(Integer intId)
	{
		try {
			usuarios.deleteById(intId);	
		} catch (EmptyResultDataAccessException e) {
			throw new UsuarioNaoEncontradoException("Usuário não encontrado");
		}
	}

	public Usuario converteUsuarioDtoParaUsuario(UsuarioListaDto usuarioDto)
	{
		Usuario usuario = new Usuario();
		usuario.setIntIdUsuario(usuarioDto.getIntIdUsuario());
		usuario.setStrSenhaUsuario((usuarioDto.getIntIdUsuario() != null ? getUsuario(usuarioDto.getIntIdUsuario()).getStrSenhaUsuario(): null));
		usuario.setStrNomeUsuario(usuarioDto.getStrNomeUsuario());
		usuario.setStrLoginUsuario(usuarioDto.getStrLoginUsuario());
		usuario.setStrEmailUsuario(usuarioDto.getStrEmailUsuario());
		usuario.setBolAtivoUsuario(usuarioDto.getBolAtivoUsuario());
		usuario.setIntAreaUsuario(usuarioDto.getIntAreaUsuario());
		usuario.setIntTipoAreaUsuario(usuarioDto.getIntTipoAreaUsuario());
		return usuario;
	}
	public UsuarioListaDto converteUsuarioParaUsuarioDto(Usuario usuario)
	{
		UsuarioListaDto usuarioDto = new UsuarioListaDto(
				usuario.getIntIdUsuario(), 
				usuario.getStrNomeUsuario(), 
				usuario.getStrLoginUsuario(), 
				usuario.getStrEmailUsuario(), 
				usuario.getBolAtivoUsuario(),
				usuario.getIntAreaUsuario(),
				usuario.getIntTipoAreaUsuario());
		return usuarioDto;
	}
	
	public List<UsuarioListaDto> atribuiUsuarioDto(List<Usuario> lstUsuario)
	{
		List<UsuarioListaDto> lstUsuarioDto = new ArrayList<>();
		for (int i = 0; i < lstUsuario.size(); i++) 
		{
			lstUsuarioDto.add(new UsuarioListaDto(lstUsuario.get(i).getIntIdUsuario(), 
												  lstUsuario.get(i).getStrNomeUsuario(), 
												  lstUsuario.get(i).getStrLoginUsuario(), 
												  lstUsuario.get(i).getStrEmailUsuario(), 
												  lstUsuario.get(i).getBolAtivoUsuario(),
												  lstUsuario.get(i).getIntAreaUsuario(),
												  lstUsuario.get(i).getIntTipoAreaUsuario()));
		}
		return lstUsuarioDto;
	}
}
