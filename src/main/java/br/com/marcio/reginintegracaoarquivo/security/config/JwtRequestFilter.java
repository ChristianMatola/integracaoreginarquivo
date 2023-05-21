package br.com.marcio.reginintegracaoarquivo.security.config;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import br.com.marcio.reginintegracaoarquivo.padrao.util.UtilConfiguracao;
import br.com.marcio.reginintegracaoarquivo.security.service.JwtUserDetailsServiceImpl;
import io.jsonwebtoken.ExpiredJwtException;
import licencasoftware.controller.Validacao;

@Component
public class JwtRequestFilter  extends OncePerRequestFilter {

	@Autowired
	private JwtUserDetailsServiceImpl jwtUserDetailsService;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		final String requestTokenHeader = request.getHeader("Authorization");
		int intExpirado = 0;
		HttpServletRequest req = (HttpServletRequest) request;
	    HttpServletResponse res = (HttpServletResponse) response;
		
	    String username = null;
		String jwtToken = null;

		// JWT Token is in the form "Bearer token". Remove Bearer word and get
		// only the Token

		if (requestTokenHeader != null && requestTokenHeader.startsWith("Bearer ")) {
			jwtToken = requestTokenHeader.substring(7);
			//username = jwtTokenUtil.getUsernameFromToken(jwtToken);
			
			try {
				username = jwtTokenUtil.getUsernameFromToken(jwtToken);
			} catch (IllegalArgumentException e) {	
				System.out.println("Impossível de obter o Token!");
			} catch (ExpiredJwtException e) {
				System.out.println("Token expirado!");
				intExpirado = 1;
			}
		} else {
			logger.warn("JWT Token - a string não começa com 'Bearer'.");
		}
		//ValidaLicenca na requisição
		licencasoftware.controller.Validacao c = new Validacao();
		String[][] liberacao = c.validacaoLicenca(UtilConfiguracao.lic_cliente, UtilConfiguracao.lic_sistema);
		if (liberacao[0][1].equals("401")) {
			res.setStatus(401);
			res.sendError(HttpServletResponse.SC_UNAUTHORIZED, liberacao[0][2]);
		}
		
		if (intExpirado == 1)
		{
			//response.setStatus(401);
			//response.sendError(401);
			res.setStatus(401);
			res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
			//return;
		}

		// Once we get the token validate it.
		Authentication aaa = SecurityContextHolder.getContext().getAuthentication();
		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			UserDetails userDetails = this.jwtUserDetailsService.loadUserByUsername(username);

			// 	if token is valid configure Spring Security to manually set
			// authentication

			if (jwtTokenUtil.validateToken(jwtToken, userDetails)) {
				UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = 
						new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

				usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				// After setting the Authentication in the context, we specify
				// 	that the current user is authenticated. So it passes the
				// 	Spring Security Configurations successfully.
				SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
			}
		}

		filterChain.doFilter(req, res);
	}	
}
