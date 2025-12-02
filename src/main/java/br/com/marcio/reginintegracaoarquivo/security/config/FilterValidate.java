package br.com.marcio.reginintegracaoarquivo.security.config;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.util.UtilConfiguracao;
import br.com.marcio.reginintegracaoarquivo.security.model.JwtRequest;
import br.com.marcio.reginintegracaoarquivo.security.model.JwtUser;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import br.com.marcio.reginintegracaoarquivo.security.service.JwtUserDetailsServiceImpl;
//import licencasoftware.controller.Validacao;

@Service
public class FilterValidate {
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private JwtUserDetailsServiceImpl userDetailsService;
	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	public Response filterValidate(JwtRequest authenticationRequest) {
		Response r = new Response();
		r.setTimesatamp(System.currentTimeMillis());
		r.setTitulo("Acesso");
		
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(), 
						                                authenticationRequest.getPassword()));
		SecurityContextHolder.getContext().setAuthentication(authentication);
		final UserDetails userDetails = userDetailsService.loadUserByUsername(authenticationRequest.getUsername());
		
		final String token         = jwtTokenUtil.generateToken((JwtUser) userDetails, 1);
		final String token_refresh = jwtTokenUtil.generateToken((JwtUser) userDetails, 2);
		
		List<String> tokens = new ArrayList<>();
		tokens.add(token);
		tokens.add(token_refresh);

		//licencasoftware.controller.Validacao c = new Validacao();
		//String[][] liberacao = c.validacaoLicenca(UtilConfiguracao.lic_cliente, UtilConfiguracao.lic_sistema);
		/*if (liberacao[0][1].equals("401")) {
			r.setStatus(503l);
			r.setMensagem(liberacao[0][2]);
		}
		else */{
			if(token.trim() == "") {
				r.setData(null);
				r.setStatus(401l); 
			}
			else {
				r.setData(tokens);
				r.setStatus(200l);
			}
		}
		
		return r;
	}
}
