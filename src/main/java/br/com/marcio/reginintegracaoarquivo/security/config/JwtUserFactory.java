package br.com.marcio.reginintegracaoarquivo.security.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import br.com.marcio.reginintegracaoarquivo.security.model.JwtUser;
import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;
import br.com.marcio.reginintegracaoarquivo.security.model.UsuarioPermissao;

public class JwtUserFactory 
{
	private JwtUserFactory() {	    }

    public static JwtUser create(Usuario usuario, List<UsuarioPermissao> lstUsuarioPermissao) 
    {
        return new JwtUser(
	                usuario.getIntIdUsuario(),
	                usuario.getStrLoginUsuario(),
	                usuario.getStrSenhaUsuario(),
	                usuario.getStrEmailUsuario(),
	                usuario.getBolAtivoUsuario(),
	                usuario.getStrNomeUsuario(),
	                usuario.getIntAreaUsuario(),
	                usuario.getIntTipoAreaUsuario(),
	                mapToGrantedAuthorities(lstUsuarioPermissao)
	        );
    }

    private static List<GrantedAuthority> mapToGrantedAuthorities(List<UsuarioPermissao> lstUsuarioPermissao) 
    {
    	List<GrantedAuthority> lstPermissao = new ArrayList<>();
    	
    	for (UsuarioPermissao usuarioPermissao : lstUsuarioPermissao) 
    	{
    		lstPermissao.add(new SimpleGrantedAuthority(usuarioPermissao.getPermissao().getStrNomePermissao()));
		}
    	
    	return   lstPermissao;
    }
}
