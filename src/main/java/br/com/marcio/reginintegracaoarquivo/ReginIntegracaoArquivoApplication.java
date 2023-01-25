package br.com.marcio.reginintegracaoarquivo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class ReginIntegracaoArquivoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReginIntegracaoArquivoApplication.class, args);
		
		String xxx = new BCryptPasswordEncoder().encode("123456");
		//System.out.println("xxxxxxxxxxxxxxx: " + xxx);
		//xxx = "";

	}

}
