insert into gender(id) values (1);
insert into gender_lang(id, lang_id, description)
values (1, 1, 'Masculino');
insert into gender_lang(id, lang_id, description)
values (1, 2, 'Male');

insert into gender(id) values (2);
insert into gender_lang(id, lang_id, description)
values (2, 1, 'Femenino');
insert into gender_lang(id, lang_id, description)
values (2, 2, 'Female');

insert into gender(id) values (3);
insert into gender_lang(id, lang_id, description)
values (3, 1, 'No binario');
insert into gender_lang(id, lang_id, description)
values (3, 2, 'Non-binary');

insert into gender(id) values (4);
insert into gender_lang(id, lang_id, description)
values (4, 1, 'Prefiero no decirlo');
insert into gender_lang(id, lang_id, description)
values (4, 2, 'Prefer not to say');

select setval('gender_id_seq', 4);