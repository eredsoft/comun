insert into communities(id, code, country_id)
values (1, '01', 1);
insert into communities_lang (id, lang_id, description)
values (1, 1, 'Andalucía');
insert into communities_lang (id, lang_id, description)
values (1, 2, 'Andalusia');

insert into communities(id, code, country_id)
values (2, '02', 1);
insert into communities_lang (id, lang_id, description)
values (2, 1, 'Aragón');
insert into communities_lang (id, lang_id, description)
values (2, 2, 'Aragon');

insert into communities(id, code, country_id)
values (3, '03', 1);
insert into communities_lang (id, lang_id, description)
values (3, 1, 'Asturias');
insert into communities_lang (id, lang_id, description)
values (3, 2, 'Asturias');

insert into communities(id, code, country_id)
values (4, '04', 1);
insert into communities_lang (id, lang_id, description)
values (4, 1, 'Baleares');
insert into communities_lang (id, lang_id, description)
values (4, 2, 'Balearic Islands');

insert into communities(id, code, country_id)
values (5, '05', 1);
insert into communities_lang (id, lang_id, description)
values (5, 1, 'Canarias');
insert into communities_lang (id, lang_id, description)
values (5, 2, 'Canary Islands');

insert into communities(id, code, country_id)
values (6, '06', 1);
insert into communities_lang (id, lang_id, description)
values (6, 1, 'Cantabria');
insert into communities_lang (id, lang_id, description)
values (6, 2, 'Cantabria');

insert into communities(id, code, country_id)
values (7, '07', 1);
insert into communities_lang (id, lang_id, description)
values (7, 1, 'Castilla Y León');
insert into communities_lang (id, lang_id, description)
values (7, 2, 'Castile and León');

insert into communities(id, code, country_id)
values (8, '08', 1);
insert into communities_lang (id, lang_id, description)
values (8, 1, 'Castilla-La Mancha');
insert into communities_lang (id, lang_id, description)
values (8, 2, 'Castile-La Mancha');

insert into communities(id, code, country_id)
values (9, '09', 1);
insert into communities_lang (id, lang_id, description)
values (9, 1, 'Cataluña');
insert into communities_lang (id, lang_id, description)
values (9, 2, 'Catalonia');

insert into communities(id, code, country_id)
values (10, '10', 1);
insert into communities_lang (id, lang_id, description)
values (10, 1, 'Comunidad Valenciana');
insert into communities_lang (id, lang_id, description)
values (10, 2, 'Valencian Community');

insert into communities(id, code, country_id)
values (11, '11', 1);
insert into communities_lang (id, lang_id, description)
values (11, 1, 'Extremadura');
insert into communities_lang (id, lang_id, description)
values (11, 2, 'Extremadura');

insert into communities(id, code, country_id)
values (12, '12', 1);
insert into communities_lang (id, lang_id, description)
values (12, 1, 'Galicia');
insert into communities_lang (id, lang_id, description)
values (12, 2, 'Galicia');

insert into communities(id, code, country_id)
values (13, '13', 1);
insert into communities_lang (id, lang_id, description)
values (13, 1, 'Madrid');
insert into communities_lang (id, lang_id, description)
values (13, 2, 'Madrid');

insert into communities(id, code, country_id)
values (14, '14', 1);
insert into communities_lang (id, lang_id, description)
values (14, 1, 'Murcia');
insert into communities_lang (id, lang_id, description)
values (14, 2, 'Murcia');

insert into communities(id, code, country_id)
values (15, '15', 1);
insert into communities_lang (id, lang_id, description)
values (15, 1, 'Navarra');
insert into communities_lang (id, lang_id, description)
values (15, 2, 'Navarre');

insert into communities(id, code, country_id)
values (16, '16', 1);
insert into communities_lang (id, lang_id, description)
values (16, 1, 'Pais Vasco');
insert into communities_lang (id, lang_id, description)
values (16, 2, 'Basque Country');

insert into communities(id, code, country_id)
values (17, '17', 1);
insert into communities_lang (id, lang_id, description)
values (17, 1, 'La Rioja');
insert into communities_lang (id, lang_id, description)
values (17, 2, 'La Rioja');

insert into communities(id, code, country_id)
values (18, '18', 1);
insert into communities_lang (id, lang_id, description)
values (18, 1, 'Ceuta');
insert into communities_lang (id, lang_id, description)
values (18, 2, 'Ceuta');

insert into communities(id, code, country_id)
values (19, '19', 1);
insert into communities_lang (id, lang_id, description)
values (19, 1, 'Melilla');
insert into communities_lang (id, lang_id, description)
values (19, 2, 'Melilla');

SELECT setval('communities_id_seq', 19);