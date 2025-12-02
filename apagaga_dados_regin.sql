select * from AISE.tribcadastrogeral t where cadastrogeral = 152548

select * from aise.tipologradouro t 
select * from aise.logradouro l where tipologradouro = null

select * from aise.tribcontratosocialpessoa where idkey = 20116
select * from aise.tribcadastrogeral limit 1
select * from aise.enderecopessoa e where pessoa = 150015

delete from integracaoregin.ruc_relat_prof;
delete from integracaoregin.ruc_prof;
delete from integracaoregin.ruc_comp;
delete from integracaoregin.ruc_estab;
delete from integracaoregin.ruc_actv_econ;7
delete from integracaoregin.tab_actv_econ;
delete from integracaoregin.tab_inform_Extra_junta;
delete from integracaoregin.psc_prot_evento_rfb;
delete from integracaoregin.ruc_general;
delete from integracaoregin.arquivos;

select * from aise.pessoa where trim(cnpj_cpf) = '83643680791'
select * from aise.contatopessoa c where pessoa = 170482
select * from aise.tribcadastromobiliario t where juntacomercial is not null
select * from aise.tribmobiliariosituacao t where cadastrogeral = 80008524
select * from aise.tribcadastrogeral where cadastrogeral = 80008524
select * from aise.tribcadastromobiliario where cadastrogeral = 80008524
select * from aise.tribcontratosocial where cadastrogeral = 80008524
133332





select * from aise.pessoa where pessoa = 170483
select * from aise.enderecopessoa where pessoa = 174809
insert into aise.enderecopessoa(
pessoa, sequencia, tipoendereco, domiciliofiscalestabelecido, logradouro, numero       , complemento, cidade, bairro, cep       , unidadefederacao) 
values(174809, 3        , 3           , 'S'                        , 330001    , '798'        , '- PARTE'  , 7102  , 2331  , '25953236', 'RJ'            )

select * from aise.tribcontratosocialpessoa where cadastrogeral = 80042226;
select * from aise.tribcontratosocial t where cadastrogeral = 80042242
select * from aise.tribcadastromobiliario t where cadastrogeral = 80042242
select cadastromo0_.cadastrogeral as cadastro1_10_, cadastromo0_.tipocadastro as tipocada2_10_, cadastromo0_.areabombeiro as areabomb3_10_, cadastromo0_.areaconstruida as areacons4_10_, cadastromo0_.areapatio as areapati5_10_, cadastromo0_.areapublicidade1 as areapubl6_10_, cadastromo0_.areapublicidade2 as areapubl7_10_, cadastromo0_.areautilizada as areautil8_10_, cadastromo0_.atividadeprincipal as atividad9_10_, cadastromo0_.cadastrogeralimobiliario as cadastr10_10_, cadastromo0_.categoriamobiliario as categor11_10_, cadastromo0_.classificacaomobiliario as classif12_10_, cadastromo0_.cmcresponsavel as cmcresp13_10_, cadastromo0_.dataabertura as dataabe14_10_, cadastromo0_.dataalvara as dataalv15_10_, cadastromo0_.dataauditoriafim as dataaud16_10_, cadastromo0_.dataauditoriainicio as dataaud17_10_, cadastromo0_.dataencerramento as dataenc18_10_, cadastromo0_.datahomologacao as datahom19_10_, cadastromo0_.datainicioatividades as dataini20_10_, cadastromo0_.dataultimafiscalizacao as datault21_10_, cadastromo0_.datavalidadealvara as dataval22_10_, cadastromo0_.dispensanotafiscal as dispens23_10_, cadastromo0_.entidade as entidad24_10_, cadastromo0_.exercicioalvara as exercic25_10_, cadastromo0_.exerciciolaudo as exercic26_10_, cadastromo0_.exercprocessoabertura as exercpr27_10_, cadastromo0_.exercprocessoencerramento as exercpr28_10_, cadastromo0_.gerente as gerente29_10_, cadastromo0_.graurisco as grauris30_10_, cadastromo0_.idcadastromobiliarioiss as idcadas31_10_, cadastromo0_.idnaturezajuridica as idnatur32_10_, cadastromo0_.idnotificacaofiscalizacao as idnotif33_10_, cadastromo0_.idprocessoabertura as idproce34_10_, cadastromo0_.idprocessoencerramento as idproce35_10_, cadastromo0_.iniciorecolhimentoissmunicipio as inicior36_10_, cadastromo0_.inscricaoestadual as inscric37_10_, cadastromo0_.juntacomercial as juntaco38_10_, cadastromo0_.laudo as laudo39_10_, cadastromo0_.lotacaovistoria as lotacao40_10_, cadastromo0_.microempresa as microem41_10_, cadastromo0_.numeroalvara as numeroa42_10_, cadastromo0_.numeroregistro as numeror43_10_, cadastromo0_.observacaoalvara as observa44_10_, cadastromo0_.pessoaempresa as pessoae45_10_, cadastromo0_.pessoamobiliario as pessoam46_10_, cadastromo0_.qtdefuncionario as qtdefun47_10_, cadastromo0_.ramoatividade as ramoati48_10_, cadastromo0_.recolhimentoissmunicipio as recolhi49_10_, cadastromo0_.registrofederal as registr50_10_, cadastromo0_.setorvistoria as setorvi51_10_, cadastromo0_.substituicaotributaria as substit52_10_, cadastromo0_.supersimples as supersi53_10_, cadastromo0_.supersimplesanexo as supersi54_10_, cadastromo0_.telefone as telefon55_10_, cadastromo0_.tipocadastroimobiliario as tipocad56_10_, cadastromo0_.tipoprocessoabertura as tipopro57_10_, cadastromo0_.tribcadastrogeral_idkey as tribcad58_10_ from aise.tribcadastromobiliario cadastromo0_ where cadastromo0_.cadastrogeral=80042236
668308 835
select * from aise.bairro where bairro = 1143
select * from aise.tribcadastrogeral where cadastrogeral = 80042236
select NEXTVAL('aise.S_TRIBCADASTROGERAL_ID');
select * from aise.pessoa where cnpj_cpf = '17023758000148'

select * from integracaoregin.ruc_estab re where re.res_rge_pra_protocolo = '0902827907'
select * from aise.tribcadastrogeral where pessoa = 150015

select * from aise.modulo m 

select * from aise.pessoa where pessoa = 1000000020

select * 
			    from aise.tribcadastrogeral inner join 
			aise.pessoa on(pessoa.pessoa = tribcadastrogeral.pessoa) 
			where trim(pessoa.cnpj_cpf) = '21504649000110' 
			and tribcadastrogeral.tipocadastro = 2

--select * from integracaoregin.ruc_general as a where a.rge_pra_protocolo = '8920215320018';
select * from integracaoregin.arquivos a2 
select * from aise.tribproprietario where tipocadastro = 2 and cadastrogeral = 152558
alter table aise.tribproprietario  enable trigger all
select * from aise.tribproprietariohistory where tipocadastro = 2 and cadastrogeral = 152558

select * from aise.logradouro l where descricao = '10R GREGORIO PINTO' and cidade = 3243
select l from aise.Logradouro l where l.descricao like '%10R GREGORIO PINTO%' and l.Cidade = 3243 order by l.Logradouro desc
select * from aise.tribcadastromobiliario t 
select integracaoregin.apagaimportacao(152558, '0020227792246');




CREATE OR REPLACE FUNCTION integracaoregin.apagaimportacao(cod integer, prot varchar)
 RETURNS void 
 LANGUAGE plpgsql
AS $function$
begin
	delete from aise.enderecopessoa e where pessoa in(select pessoa from aise.tribcontratosocialpessoa where cadastrogeral = cod);
	delete from aise.contatopessoa e where pessoa in(select pessoa from aise.tribcontratosocialpessoa where cadastrogeral = cod);
	delete from aise.bancopessoa e where pessoa in(select pessoa from aise.tribcontratosocialpessoa where cadastrogeral = cod);
	create table public.xxxpessoa as select pessoa from aise.tribcontratosocialpessoa where cadastrogeral = cod;
	delete from aise.tribcontratosocialpessoa where cadastrogeral = cod;
	--delete from aise.pessoa where pessoa in(select pessoa from public.xxxpessoa);
	drop table public.xxxpessoa;
	delete from aise.tribcontratosocial where cadastrogeral = cod;
	delete from aise.tribmobiliarioatividade where cadastrogeral = cod;
	delete from aise.tribmobiliariocnae where cadastrogeral = cod;
	delete from aise.tribmobiliariosituacao where cadastrogeral = cod;
	delete from aise.tribcadastromobiliario where cadastrogeral = cod;
	delete from aise.tribcadastrogeralisencao where cadastrogeral = cod;
	delete from aise.tribcadastrogeral where tipocadastro = 2 and cadastrogeral = cod;
	
	
	delete from integracaoregin.ruc_relat_prof as a where a.rrp_rge_pra_protocolo = prot;
	delete from integracaoregin.ruc_prof as a where a.rpr_rge_pra_protocolo = prot;
	delete from integracaoregin.ruc_comp as a where a.rco_rge_pra_protocolo = prot;
	delete from integracaoregin.ruc_estab as a where a.res_rge_pra_protocolo = prot;
	delete from integracaoregin.ruc_actv_econ as a where a.rae_rge_pra_protocolo = prot;
	delete from integracaoregin.tab_actv_econ as a where not exists(select 1 from integracaoregin.ruc_actv_econ as b where
	b.id_rucgeneral = a.id_rucgeneral);
	delete from integracaoregin.tab_inform_Extra_junta as a where not exists(select 1 from integracaoregin.ruc_actv_econ as b where
	b.id_rucgeneral = a.id_rucgeneral);
	delete from integracaoregin.psc_prot_evento_rfb as a where a.pev_pro_protocolo  = prot;
	delete from integracaoregin.ruc_general as a where a.rge_pra_protocolo = prot;
	delete from integracaoregin.arquivos as a where nome_arquivo like '%'|| prot || '%';  
end;
$function$
;


select integracaoregin.apagaimportacaoregin('0020228045398')


CREATE OR REPLACE FUNCTION integracaoregin.apagaimportacaoregin(prot varchar)
 RETURNS varchar(1) 
 LANGUAGE plpgsql
AS $function$
begin	
	delete from integracaoregin.ruc_relat_prof as a where a.rrp_rge_pra_protocolo = prot;
	delete from integracaoregin.ruc_prof as a where a.rpr_rge_pra_protocolo = prot;
	delete from integracaoregin.ruc_comp as a where a.rco_rge_pra_protocolo = prot;
	delete from integracaoregin.ruc_estab as a where a.res_rge_pra_protocolo = prot;
	delete from integracaoregin.ruc_actv_econ as a where a.rae_rge_pra_protocolo = prot;
	delete from integracaoregin.tab_actv_econ as a where not exists(select 1 from integracaoregin.ruc_actv_econ as b where b.id_rucgeneral = a.id_rucgeneral);
	delete from integracaoregin.tab_inform_Extra_junta as a where not exists(select 1 from integracaoregin.ruc_actv_econ as b where b.id_rucgeneral = a.id_rucgeneral);
	delete from integracaoregin.psc_prot_evento_rfb as a where a.pev_pro_protocolo  = prot;
	delete from integracaoregin.ruc_general as a where a.rge_pra_protocolo = prot;
	delete from integracaoregin.arquivos as a where nome_arquivo like '%'|| prot || '%';

	return 'apagado';
end;
$function$
;

select * from integracaoregin.apagaimportacaoregin('0020227289404')


select * from integracaoregin.ruc_prof rp where rp.rpr_rge_pra_protocolo = '0020227289404'
