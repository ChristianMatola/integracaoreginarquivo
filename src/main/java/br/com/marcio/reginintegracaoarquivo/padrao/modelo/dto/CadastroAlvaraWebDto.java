package br.com.marcio.reginintegracaoarquivo.padrao.modelo.dto;

import java.math.BigDecimal;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter @Setter @ToString @EqualsAndHashCode
public class CadastroAlvaraWebDto {
	private BigDecimal intIdEmpresa;
	private String strCnpjCpf;
	private String strNomeEmpresa;
	private String strSituacao;
	private String strCodigoAutenticacao;
}
