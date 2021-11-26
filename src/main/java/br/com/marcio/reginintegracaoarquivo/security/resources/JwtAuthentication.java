package br.com.marcio.reginintegracaoarquivo.security.resources;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import br.com.marcio.reginintegracaoarquivo.security.config.JwtTokenUtil;
import br.com.marcio.reginintegracaoarquivo.security.model.JwtRequest;
import br.com.marcio.reginintegracaoarquivo.security.model.JwtUser;
import br.com.marcio.reginintegracaoarquivo.security.response.Response;
import br.com.marcio.reginintegracaoarquivo.security.service.JwtUserDetailsServiceImpl;

@RestController
@CrossOrigin(origins = "*")
public class JwtAuthentication {
	
	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@Autowired
	private JwtUserDetailsServiceImpl userDetailsService;

	@RequestMapping(value = "/api/reginimportacaoarquivo/autenticar", method = RequestMethod.POST)
	public ResponseEntity<Response> createAuthenticationToken(@RequestBody JwtRequest authenticationRequest) 
			throws AuthenticationException {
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

		//return ResponseEntity.ok(new JwtResponse(token));
		Response r = new Response();
		r.setTimesatamp(System.currentTimeMillis());
		r.setTitulo("Retorno");
		if(token.trim() == "") {
			r.setData(null);
			r.setStatus(401l); 
		}
		else {
			r.setData(tokens);
			r.setStatus(200l);
		}
		return ResponseEntity.status(HttpStatus.OK).body(r);
		//return ResponseEntity.ok(tokens);
	}

	@RequestMapping(value="/api/reginimportacaoarquivo/atualizar", method = RequestMethod.POST)
	public ResponseEntity<?> atualizaToken(@RequestBody String strToken)
	{
		//final UserDetails userDetails = userDetailsService.loadUserByUsername(authenticationRequest.getUsername());
		final String token = jwtTokenUtil.refreshToken(strToken);
		final String token_refresh = jwtTokenUtil.refreshTokenRefresh(strToken);
		
		List<String> tokens = new ArrayList<>();
		tokens.add(token);
		tokens.add(token_refresh);
		
		return ResponseEntity.ok(tokens);
	}

	//@RequestMapping(value="/api/atualizar", method = RequestMethod.POST)
	public ResponseEntity<?> gerarRefreshTokenJwt(HttpServletRequest request) {
		System.out.println("Gerando refresh token JWT.");
		Optional<String> token = Optional.ofNullable(request.getHeader("Authorization"));
		
		if (token.isPresent() && token.get().startsWith("Bearer")) {
			token = Optional.of(token.get().substring(7));
        }
		
		/*if (!token.isPresent()) {
			System.out.println("Token não informado.");
		} else if (!jwtTokenUtil.tokenValido(token.get())) {
			response.getErrors().add("Token inválido ou expirado.");
		}*/
		/*
		if (!response.getErrors().isEmpty()) { 
			return ResponseEntity.badRequest().body(response);
		}*/
		
		String refreshedToken = jwtTokenUtil.refreshToken(token.get());
		//response.setData(new TokenDto(refreshedToken));
		return ResponseEntity.ok("ok");
	}
	
	

	private void authenticate(String username, String password) throws Exception {

		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		} catch (DisabledException e) {
			throw new Exception("USER_DISABLED", e);
		} catch (BadCredentialsException e) {
			throw new Exception("INVALID_CREDENTIALS", e);
		}
	}
}
