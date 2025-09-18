insert into marital_status(id) values (1);
insert into marital_status_lang(id, lang_id, description)
values (1, 1, 'Soltero/a');
insert into marital_status_lang(id, lang_id, description)
values (1, 2, 'Single');

insert into marital_status(id) values (2);
insert into marital_status_lang(id, lang_id, description)
values (2, 1, 'Casado/a');
insert into marital_status_lang(id, lang_id, description)
values (2, 2, 'Married');

insert into marital_status(id) values (3);
insert into marital_status_lang(id, lang_id, description)
values (3, 1, 'Divorciado/a');
insert into marital_status_lang(id, lang_id, description)
values (3, 2, 'Divorced');

insert into marital_status(id) values (4);
insert into marital_status_lang(id, lang_id, description)
values (4, 1, 'Viudo/a');
insert into marital_status_lang(id, lang_id, description)
values (4, 2, 'Widowed');

insert into marital_status(id) values (5);
insert into marital_status_lang(id, lang_id, description)
values (5, 1, 'Pareja de hecho');
insert into marital_status_lang(id, lang_id, description)
values (5, 2, 'Domestic Partnership');

insert into marital_status(id) values (6);
insert into marital_status_lang(id, lang_id, description)
values (6, 1, 'Separado/a');
insert into marital_status_lang(id, lang_id, description)
values (6, 2, 'Separated');

insert into marital_status(id) values (7);
insert into marital_status_lang(id, lang_id, description)
values (7, 1, 'Comprometido/a');
insert into marital_status_lang(id, lang_id, description)
values (7, 2, 'Engaged');

select setval('marital_status_id_seq', 7);