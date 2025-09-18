insert into language(id, code, locale)
values (1,'es', 'es-ES');
insert into language(id, code, locale)
values (2,'en', 'en-EN');

insert into language_lang(id, lang_id, description)
values (1, 1, 'Español');
insert into language_lang(id, lang_id, description)
values (1, 2, 'Spanish');

insert into language_lang(id, lang_id, description)
values (2, 1, 'Inglés');
insert into language_lang(id, lang_id, description)
values (2, 2, 'English');
SELECT setval('language_id_seq', 2);