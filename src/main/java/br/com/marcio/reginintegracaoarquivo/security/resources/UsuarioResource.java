package br.com.marcio.reginintegracaoarquivo.security.resources;

import java.text.ParseException;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.marcio.reginintegracaoarquivo.security.model.RequestPass;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.FiltroPesquisaGeral;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto.PesquisaGeralDto;
import br.com.marcio.reginintegracaoarquivo.security.dto.UsuarioListaDto;
import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import br.com.marcio.reginintegracaoarquivo.security.service.UsuarioService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value="api/reginimportacaoarquivo/usuario")
public class UsuarioResource {
	
	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	UsuarioService usuarioService;
	
	//@Value("${paginacao.qtd_por_pagina}") - colocar como parametro depois
	private int qtdPorPagina = 20;
	
	@RequestMapping(value = "/us005", method=RequestMethod.POST)
	public ResponseEntity<Response> pesquisaUsuario(@RequestBody PesquisaGeralDto pesquisaDto,
			@RequestParam(value = "pag", defaultValue = "0") int pag,
			@RequestParam(value = "tpag", defaultValue = "0") int tpag,
			@RequestParam(value = "ord", defaultValue = "id") String ord,
			@RequestParam(value = "dir", defaultValue = "DESC") String dir) throws ParseException
	{
		Page<Usuario> lstUsuario = null;
		Response response = new Response();
		PageRequest pageRequest = PageRequest.of(pag, tpag, Sort.by((dir.trim().equals("ASC") ? Sort.Direction.ASC :  Sort.Direction.DESC), ord));
		List<FiltroPesquisaGeral> lstFiltroPesquisa = pesquisaDto.getLstFiltroPesquisaGeral();
		
		if (lstFiltroPesquisa.size() == 0){
			lstUsuario = usuarioService.getUsuarioTodosPaginado(pageRequest);
		}
		else {	
			lstUsuario = usuarioService.getUsuarioPaginado(lstFiltroPesquisa, pageRequest);
		}
		response.setData(lstUsuario);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@RequestMapping(value = "/us006/{login}", method=RequestMethod.GET)
	public ResponseEntity<Response> obtemUsuarioLogin(@PathVariable("login") String strLogin)
	{
		Usuario usuario = usuarioService.getUsuario(strLogin);
		Response r = new Response();
		r.setTitulo("Dados Usuario");
		r.setTimesatamp(System.currentTimeMillis());
		r.setData(usuario);
		r.setStatus(200l);
		
		//UsuarioListaDto userRetorno = new UsuarioListaDto(usuario.getIntIdUsuario(), usuario.getStrNomeUsuario(), usuario.getStrLoginUsuario(), usuario.getStrEmailUsuario(), usuario.getBolAtivoUsuario(), usuario.getIntTipoUsuario(), usuario.getStrPathImgPerfil());
		return ResponseEntity.status(HttpStatus.OK).body(r);
	}
	
	@GetMapping(value="/us001/{id}")
	public ResponseEntity<Response> obtemUsuarioId(@PathVariable("id") Integer intId){
		Usuario usuario = usuarioService.getUsuario(intId);
		Response r = new Response();
		r.setTimesatamp(System.currentTimeMillis());
		r.setTitulo("obtemUsuarioId");
		if (usuario == null) {
			r.setData(usuario);
			r.setStatus(404l);
		}
		else {
			r.setData(usuario);
			r.setStatus(200l);
		}
		return  ResponseEntity.status(HttpStatus.OK).body(r);
	}
	
	/*@RequestMapping(value = "/us002", method=RequestMethod.POST)
	public ResponseEntity<UsuarioListaDto> salvarUsuario(@Valid @RequestBody Usuario usuario)
	{
		Usuario usuarioCadastro = usuarioService.salvarUsuario(usuario, ""); //usuarioService.converteUsuarioDtoParaUsuario(usuario), "E");
		return ResponseEntity.status(HttpStatus.OK).body(usuarioService.converteUsuarioParaUsuarioDto(usuarioCadastro));
	}*/
	
	@RequestMapping(value = "/us003", method=RequestMethod.POST)
	public ResponseEntity<Response> novoUsuario(@Valid @RequestBody Usuario usuario)
	{
		Response r = new Response();
		r = usuarioService.salvarUsuario(usuario, ""); //usuarioService.converteUsuarioDtoParaUsuario(usuario), "I");
		
		return ResponseEntity.status(HttpStatus.OK).body(r);
	}	
	
	@DeleteMapping(value = "/us004/{intId}")
	public ResponseEntity<Void> apagarUsuario(@PathVariable("intId") Integer intId)
	{
		usuarioService.apagarUsuario(intId);	
		return ResponseEntity.noContent().build();
	}
	
	@RequestMapping(value = "/us099", method=RequestMethod.POST)
	public ResponseEntity<Response> alterarSenhaUsuarioInterno(@Valid 
			@RequestBody RequestPass reqPass)
	{
		Response response = new Response();
		
		Authentication authentication = 
				authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
						              reqPass.getUsuario(), 
						              reqPass.getSenha()));
		SecurityContextHolder.getContext().setAuthentication(authentication);

		Usuario usuario = usuarioService.getUsuario(reqPass.getUsuario());
		usuario.setStrSenhaUsuario(reqPass.getSenhanova());
		Response r = usuarioService.salvarUsuarioSenhaNova(usuario);
		
		response.setData("ok");
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
