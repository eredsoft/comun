insert into holiday_types (id) values (1);
insert into holiday_types_lang (id, lang_id, description)
values (1, 1, 'Festivo nacional');
insert into holiday_types_lang (id, lang_id, description)
values (1, 2, 'National holiday');

insert into holiday_types (id) values (2);
insert into holiday_types_lang (id, lang_id, description)
values (2, 1, 'Festivo regional');
insert into holiday_types_lang (id, lang_id, description)
values (2, 2, 'Regional holiday');

insert into holiday_types (id) values (3);
insert into holiday_types_lang (id, lang_id, description)
values (3, 1, 'Festivo provincial');
insert into holiday_types_lang (id, lang_id, description)
values (3, 2, 'Provincial holiday');

insert into holiday_types (id) values (4);
insert into holiday_types_lang (id, lang_id, description)
values (4, 1, 'Festivo local');
insert into holiday_types_lang (id, lang_id, description)
values (4, 2, 'Local holiday');

SELECT setval('holiday_types_id_seq', 4);