insert into document_types(id) values (1);
insert into document_types_lang(id, lang_id, description) values (1, 1, 'DNI');
insert into document_types_lang(id, lang_id, description) values (1, 2, 'DNI_en');

select setval('document_types_id_seq', 1);