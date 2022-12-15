package br.com.marcio.reginintegracaoarquivo.padrao.modelo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(schema="integracaoregin", name="tab_inform_extra_junta")
@Getter @Setter @ToString @EqualsAndHashCode
public class TabInformExtraJunta {
	@Id
	@SequenceGenerator(
			name="TabInformExtraJuntaSeq", 
			sequenceName="tab_inform_extra_junta_id_tabinformextrajunta", 
			allocationSize = 1,
			schema = "integracaoregin")
	@GeneratedValue(
			strategy=GenerationType.SEQUENCE, 
            generator = "TabInformExtraJuntaSeq")
	@Column(name = "id_tabinformextrajunta", nullable = false, unique = true)
	private Integer intIdTabInformExtraJunta;

	@Column(name = "id_rucgeneral", nullable = false, unique = false)
	private Integer intIdRucGeneral;

	@Column(nullable = true, unique = false, scale = 20)
	private String tieprotocolo;

	@Column(nullable = true, unique = false, scale = 15)
	private String tie_cpf_cnpj;

	@Column
	private Integer tie_tipo_relacao;

	@Column(nullable = true, unique = false, scale = 3)
	private String tie_ddd_fone1;

	@Column(nullable = true, unique = false, scale = 9)
	private String tie_fone1;

	@Column(nullable = true, unique = false, scale = 3)
	private String tie_ddd_fone2;

	@Column(nullable = true, unique = false, scale = 9)
	private String tie_fone2;

	@Column(nullable = true, unique = false, scale = 3)
	private String tie_ddd_fax;

	@Column(nullable = true, unique = false, scale = 9)
	private String tie_fax;

	@Column(nullable = true, unique = false, scale = 2)
	private String tie_tipo_unidade;

	@Column(nullable = true, unique = false, scale = 1)
	private String tie_orgao_registro;

	@Column(nullable = true, unique = false, scale = 15)
	private String tie_cnpj_registro;

	@Column(nullable = true, unique = false, scale = 2)
	private String tie_forma_atuacao;

	@Column(nullable = true, unique = false, scale = 250)
	private String tie_email;

	@Column(nullable = true, unique = false, scale = 80)
	private String tie_distrito;

	@Column(nullable = true, unique = false, scale = 100)
	private String tie_tipo_estab_rfb;

	@Column(nullable = true, unique = false, scale = 100)
	private String tie_forma_atuacao_outros;
}
