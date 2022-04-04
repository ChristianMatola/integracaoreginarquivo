package br.com.marcio.reginintegracaoarquivo.security.config;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebSecurity
@EnableWebMvc
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig  extends WebSecurityConfigurerAdapter {

	@Autowired
	private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
	
	@Autowired
	private UserDetailsService jwtUserDetailsService;

	@Autowired
	private JwtRequestFilter jwtRequestFilter;
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	@Override
	public AuthenticationManager authenticationManagerBean() throws Exception {
		return super.authenticationManagerBean();
	}
	
	@Override
	protected void configure(HttpSecurity httpSecurity) throws Exception {
		
		httpSecurity.cors().and().
		csrf().disable()
        // make sure we use stateless session; session won't be used to store user's state.
        .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        .and()
        // authorization requests config
        .authorizeRequests()
        // allow all who are accessing "auth" service
        .antMatchers(/*"/api/parecerregin/protocolo/**",*/
        			 "/api/reginimportacaoarquivo/autenticar", 
        		     "/api/reginimportacaoarquivo/atualizar",
        		     "/api/reginimportacaoarquivo/arquivo/**",
        		     /*"/api/reginimportacaoarquivo/cadastroelotech/**",*/
        		     "/api/reginimportacaoarquivo/tipocontribuinte/**",
        		     "/api/reginimportacaoarquivo/tipoempresa/**",
        		     "/api/reginimportacaoarquivo/alvaraweb/**",
        		     "/api/reginimportacaoarquivo/tipocontribuinte/**"
        		     ).permitAll().antMatchers(HttpMethod.OPTIONS, "/**").permitAll()
        // must be an admin if trying to access admin area (authentication is also required here)
        //.antMatchers("/v1/cooks/**").hasAuthority("ADMIN")
        //for other uris
        //   .antMatchers(HttpMethod.GET, "/v1/**").hasRole("USER")
        // Any other request must be authenticated
        .anyRequest().authenticated()
        .and()
        // handle an authorized attempts
        .exceptionHandling().authenticationEntryPoint((req, rsp, e) -> rsp.sendError(HttpServletResponse.SC_UNAUTHORIZED))
        .and()
        // Add a filter to validate the tokens with every request
        .addFilterAfter(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class)
        .addFilter(jwtRequestFilter);;
        //.and()
        // Add a filter to validate the tokens with every request
        //.addFilterAfter(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class)
        //.addFilter(jwtRequestFilter);
		
		
		/*
		
		// We don't need CSRF for this example
				httpSecurity.csrf().disable()
						// dont authenticate this particular request
						.authorizeRequests().antMatchers("/api/autenticar", "/api/cadastroimobiliario").permitAll().antMatchers(HttpMethod.OPTIONS, "/**")
						.permitAll().
						// all other requests need to be authenticated
						anyRequest().authenticated().and().
						// make sure we use stateless session; session won't be used to
						// store user's state.
						exceptionHandling().authenticationEntryPoint(jwtAuthenticationEntryPoint)
						.and()
						.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
						.and()
						.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class)
						.exceptionHandling().authenticationEntryPoint(jwtAuthenticationEntryPoint);

				// Add a filter to validate the tokens with every request
				httpSecurity.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
				
		*/
	}
}
