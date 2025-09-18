insert into holidays(id, holiday_type_id, holiday_date)
values (1, 1, '2024-01-01');
insert into holidays_lang(id, lang_id, description)
values (1, 1, 'Año Nuevo');
insert into holidays_lang(id, lang_id, description)
values (1, 2, 'New Year');

insert into holidays(id, holiday_type_id, holiday_date)
values (2, 1, '2024-01-06');
insert into holidays_lang(id, lang_id, description)
values (2, 1, 'Epifanía del Señor');
insert into holidays_lang(id, lang_id, description)
values (2, 2, 'Epiphany of the Lord');

insert into holidays(id, holiday_type_id, holiday_date)
values (3, 2, '2024-03-28');
insert into holidays_lang(id, lang_id, description)
values (3, 1, 'Jueves Santo');
insert into holidays_lang(id, lang_id, description)
values (3, 2, 'Maundy Thursday');

insert into holidays(id, holiday_type_id, holiday_date)
values (4, 1, '2024-03-29');
insert into holidays_lang(id, lang_id, description)
values (4, 1, 'Viernes Santo');
insert into holidays_lang(id, lang_id, description)
values (4, 2, 'Good Friday');

insert into holidays(id, holiday_type_id, holiday_date)
values (5, 1, '2024-05-01');
insert into holidays_lang(id, lang_id, description)
values (5, 1, 'Día del trabajo');
insert into holidays_lang(id, lang_id, description)
values (5, 2, 'Labor Day');

insert into holidays(id, holiday_type_id, holiday_date)
values (6, 2, '2024-05-02');
insert into holidays_lang(id, lang_id, description)
values (6, 1, 'Día de la Comunidad de Madrid');
insert into holidays_lang(id, lang_id, description)
values (6, 2, 'Community of Madrid Day');

insert into holidays(id, holiday_type_id, holiday_date)
values (7, 4, '2024-05-15');
insert into holidays_lang(id, lang_id, description)
values (7, 1, 'San Isidro Labrador');
insert into holidays_lang(id, lang_id, description)
values (7, 2, 'Saint Isidore the Laborer');

insert into holidays(id, holiday_type_id, holiday_date)
values (8, 2, '2024-07-25');
insert into holidays_lang(id, lang_id, description)
values (8, 1, 'Santiago Apóstol');
insert into holidays_lang(id, lang_id, description)
values (8, 2, 'Saint James the Apostle');

insert into holidays(id, holiday_type_id, holiday_date)
values (9, 1, '2024-08-15');
insert into holidays_lang(id, lang_id, description)
values (9, 1, 'Asunción de la Virgen');
insert into holidays_lang(id, lang_id, description)
values (9, 2, 'Assumption of the Virgin');

insert into holidays(id, holiday_type_id, holiday_date)
values (10, 1, '2024-10-12');
insert into holidays_lang(id, lang_id, description)
values (10, 1, 'Fiesta Nacional Española');
insert into holidays_lang(id, lang_id, description)
values (10, 2, 'Spanish National Day');

insert into holidays(id, holiday_type_id, holiday_date)
values (11, 1, '2024-11-01');
insert into holidays_lang(id, lang_id, description)
values (11, 1, 'Día de Todos los Santos');
insert into holidays_lang(id, lang_id, description)
values (11, 2, 'All Saints'' Day');

insert into holidays(id, holiday_type_id, holiday_date)
values (12, 4, '2024-11-09');
insert into holidays_lang(id, lang_id, description)
values (12, 1, 'Nuestra Señora de la Almudena');
insert into holidays_lang(id, lang_id, description)
values (12, 2, 'Our Lady of Almudena');

insert into holidays(id, holiday_type_id, holiday_date)
values (13, 1, '2024-12-06');
insert into holidays_lang(id, lang_id, description)
values (13, 1, 'Día de la Constitución');
insert into holidays_lang(id, lang_id, description)
values (13, 2, 'Constitution Day');

insert into holidays(id, holiday_type_id, holiday_date)
values (14, 1, '2024-12-25');
insert into holidays_lang(id, lang_id, description)
values (14, 1, 'Navidad');
insert into holidays_lang(id, lang_id, description)
values (14, 2, 'Christmas');

insert into holidays(id, holiday_type_id, holiday_date)
values (15, 2, '2024-02-28');
insert into holidays_lang(id, lang_id, description)
values (15, 1, 'Día de Andalucía');
insert into holidays_lang(id, lang_id, description)
values (15, 2, 'Andalusia Day');

insert into holidays(id, holiday_type_id, holiday_date)
values (16, 4, '2024-04-17');
insert into holidays_lang(id, lang_id, description)
values (16, 1, 'Miércoles de Feria Sevilla');
insert into holidays_lang(id, lang_id, description)
values (16, 2, 'Seville Fair Wednesday');

insert into holidays(id, holiday_type_id, holiday_date)
values (17, 4, '2024-05-30');
insert into holidays_lang(id, lang_id, description)
values (17, 1, 'Corpus Christi (Sevilla)');
insert into holidays_lang(id, lang_id, description)
values (17, 2, 'Corpus Christi (Seville)');

insert into holidays(id, holiday_type_id, holiday_date)
values (18, 2, '2024-12-09');
insert into holidays_lang(id, lang_id, description)
values (18, 1, 'Día de la Inmaculada Concepción');
insert into holidays_lang(id, lang_id, description)
values (18, 2, 'Immaculate Conception Day');

insert into holidays(id, holiday_type_id, holiday_date)
values (19, 2, '2024-09-09');
insert into holidays_lang(id, lang_id, description)
values (19, 1, 'Día de Asturias');
insert into holidays_lang(id, lang_id, description)
values (19, 2, 'Asturias Day');

insert into holidays(id, holiday_type_id, holiday_date)
values (20, 4, '2024-09-21');
insert into holidays_lang(id, lang_id, description)
values (20, 1, 'San Mateo (Oviedo)');
insert into holidays_lang(id, lang_id, description)
values (20, 2, 'Saint Matthew (Oviedo)');

SELECT setval('holidays_id_seq', 20);