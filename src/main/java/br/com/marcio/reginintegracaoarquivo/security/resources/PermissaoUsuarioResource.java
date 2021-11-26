package br.com.marcio.reginintegracaoarquivo.security.resources;

import java.net.URI;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.marcio.reginintegracaoarquivo.security.dto.AutoridadeDto;
import br.com.marcio.reginintegracaoarquivo.security.dto.UsuarioListaDto;
import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;
import br.com.marcio.reginintegracaoarquivo.security.model.UsuarioPermissao;
import br.com.marcio.reginintegracaoarquivo.security.service.UsuarioPermissaoService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value="api/geral/permissao")
public class PermissaoUsuarioResource {
	@Autowired
	UsuarioPermissaoService usuarioPermissaoService;
	
	@RequestMapping(value = "/up002/{id}", method=RequestMethod.GET)
	public ResponseEntity<List<String>> obtemUsuarioPermissaoId(@PathVariable("id") Integer intId)
	{
		List<UsuarioPermissao> lstUsuarioPermissao = usuarioPermissaoService.retUsuarioPermissao(intId);
		return ResponseEntity.status(HttpStatus.OK).body(usuarioPermissaoService.convertePermissaoAutoridade(lstUsuarioPermissao));
	}
	
	@RequestMapping(value = "/up003/{id}", method=RequestMethod.POST)
	public ResponseEntity<Void> novoUsuario(@PathVariable("id") Integer intId,  @RequestBody List<String> lstPermissao)
	{
		usuarioPermissaoService.salvar(lstPermissao, intId);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand("ok").toUri();
		return ResponseEntity.created(uri).build();
	}	
}
