package br.com.marcio.reginintegracaoarquivo.security.config;

import java.io.Serializable;

import java.util.Date;

import java.util.HashMap;

import java.util.Map;

import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.stereotype.Component;

import br.com.marcio.reginintegracaoarquivo.security.model.JwtUser;
import io.jsonwebtoken.Claims;

import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtTokenUtil implements Serializable {

	private static final long serialVersionUID = -2550185165626007488L;
	public static final long JWT_TOKEN_VALIDITY = 1 * 30 * 30;
	public static final long JWT_TOKEN_VALIDITY_REFRESH = 1 * 60 * 60;
	public static final long JWT_TOKEN_VALIDITY_ALTERA_SENHA = 1 * 30 * 30;
	//public static final long JWT_TOKEN_VALIDITY = 600000;

	@Value("${jwt.secret}")
	private String secret;

	//retrieve username from jwt token
	public String getUsernameFromToken(String token) {

		return getClaimFromToken(token, Claims::getSubject);

	}

	//retrieve expiration date from jwt token

	public Date getExpirationDateFromToken(String token) {

		return getClaimFromToken(token, Claims::getExpiration);

	}

	public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {

		final Claims claims = getAllClaimsFromToken(token);

		return claimsResolver.apply(claims);

	}

	    //for retrieveing any information from token we will need the secret key

	private Claims getAllClaimsFromToken(String token) {
		
		return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();

	}

	//check if the token has expired

	private Boolean isTokenExpired(String token) {

		final Date expiration = getExpirationDateFromToken(token);

		return expiration.before(new Date());

	}

	//generate token for user

	/*Criado por mim*/
	public String generateTokenAlteraSenha(String strLogin, String strEmail) {
		Map<String, Object> claims = new HashMap<>();
		claims.put("login", strLogin);
		claims.put("email", strEmail);
		String strRet = doGenerateTokenAlteraSenha(claims);
		return strRet;
	}
	private String doGenerateTokenAlteraSenha(Map<String, Object> claims) {
		return Jwts.builder()
				   .setClaims(claims)
				   .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY_ALTERA_SENHA * 1000))
				   .signWith(SignatureAlgorithm.HS256, "helpdesk_ID").compact();
		/*
		return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
               	.signWith(SignatureAlgorithm.HS512, secret).compact();
       	*/
	}
	/*==============*/
	public String generateToken(JwtUser userDetails, int intTipo ) {

		//intTipo = 1 - Token principal
		//        = 2 - Token Refresh
		Map<String, Object> claims = new HashMap<>();
		
		claims.put("sub", userDetails.getUsername());
		claims.put("hab", userDetails.isEnabled());
		//userDetails.getAuthorities().forEach(authority -> claims.put("role", authority.getAuthority()));
		claims.put("tipo", userDetails.getTipo());
		claims.put("role", userDetails.getAuthorities());
		claims.put("id", userDetails.getId());
		claims.put("nome", userDetails.getNome());
		claims.put("log", new Date(System.currentTimeMillis()));
		
		String strRet = (intTipo == 1 ? doGenerateToken(claims) : doGenerateTokenRefresh(claims));
		return strRet;
	}

	//while creating the token -
	//1. Define  claims of the token, like Issuer, Expiration, Subject, and the ID
	//2. Sign the JWT using the HS512 algorithm and secret key.
	//3. According to JWS Compact Serialization(https://tools.ietf.org/html/draft-ietf-jose-json-web-signature-41#section-3.1)
	//   compaction of the JWT to a URL-safe string 

	private String doGenerateToken(Map<String, Object> claims) {
		return Jwts.builder()
				   .setClaims(claims)
				   .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
				   .signWith(SignatureAlgorithm.HS256, secret).compact();
		/*
		return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
               	.signWith(SignatureAlgorithm.HS512, secret).compact();
       	*/
	}
	
	private String doGenerateTokenRefresh(Map<String, Object> claims) {
		return Jwts.builder().setClaims(claims)
				   .setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY_REFRESH * 1000))
				   .signWith(SignatureAlgorithm.HS256, secret).compact();
		/*
		return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
               	.signWith(SignatureAlgorithm.HS512, secret).compact();
               	*/
	}

	//validate token

	public Boolean validateToken(String token, UserDetails userDetails) {

		final String username = getUsernameFromToken(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}
	
	/**
	 * Cria um novo token (refresh).
	 * 
	 * @param token
	 * @return String
	 */
	public String refreshToken(String token) {
		String refreshedToken;
		try {
			Claims claims = getAllClaimsFromToken(token);
			claims.put("exp", new Date());
			refreshedToken = doGenerateToken(claims);
		} catch (Exception e) {
			refreshedToken = null;
		}
		return refreshedToken;
	}
	public String refreshTokenRefresh(String token) {
		String refreshedToken;
		try {
			Claims claims = getAllClaimsFromToken(token);
			claims.put("exp", new Date());
			refreshedToken = doGenerateTokenRefresh(claims);
		} catch (Exception e) {
			refreshedToken = null;
		}
		return refreshedToken;
	}
}
