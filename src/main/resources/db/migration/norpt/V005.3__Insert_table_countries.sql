-- 724 ESP ES (ISO 3166-2) España
insert into countries(id, alpha2, alpha3, iso_code)
values (1, 'ES', 'ESP', '3166-2');
insert into countries_lang (id, lang_id, description)
values (1, 1, 'España');
insert into countries_lang (id, lang_id, description)
values (1, 2, 'Spain');
SELECT setval('countries_id_seq', 1);