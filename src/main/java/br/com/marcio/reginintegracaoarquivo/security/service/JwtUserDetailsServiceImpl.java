package br.com.marcio.reginintegracaoarquivo.security.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.security.config.JwtUserFactory;
import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;
import br.com.marcio.reginintegracaoarquivo.security.model.UsuarioPermissao;

@Service
public class JwtUserDetailsServiceImpl  implements UserDetailsService {

    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private UsuarioPermissaoService usuarioPermissaoService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Usuario usuario = usuarioService.getUsuario(username);
        if (usuario == null) 
        {
            throw new UsernameNotFoundException(String.format("Usuário não encontrado '%s'.", username));
        } 
        else 
        {
        	List<UsuarioPermissao> lstUsuarioPermissao = usuarioPermissaoService.retUsuarioPermissao(usuario.getIntIdUsuario());
            return JwtUserFactory.create(usuario, lstUsuarioPermissao);
        }
    }
}