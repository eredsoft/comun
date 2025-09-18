insert into calendars(id, country_id, community_id, province_id, city_id)
values (11, 1, 3, 33, null);
insert into calendars_lang(id, lang_id, description)
values (11, 1, 'Calendario Regional Asturias');
insert into calendars_lang(id, lang_id, description)
values (11, 2, 'Asturias Regional Calendar');

insert into calendars(id, country_id, community_id, province_id, city_id)
values (12, 1, 1, 41, null);
insert into calendars_lang(id, lang_id, description)
values (12, 1, 'Calendario Provincial Sevilla');
insert into calendars_lang(id, lang_id, description)
values (12, 2, 'Seville Provincial Calendar');

insert into calendars(id, country_id, community_id, province_id, city_id)
values (13, 1, null, null, null);
insert into calendars_lang(id, lang_id, description)
values (13, 1, 'Calendario Especial Verano - Cristina');
insert into calendars_lang(id, lang_id, description)
values (13, 2, 'Special Summer Calendar - Cristina');

insert into calendars(id, country_id, community_id, province_id, city_id)
values (1, 1, null, null, null);
insert into calendars_lang(id, lang_id, description)
values (1, 1, 'Calendario estándar');
insert into calendars_lang(id, lang_id, description)
values (1, 2, 'Standard Calendar');

insert into calendars(id, country_id, community_id, province_id, city_id)
values (2, 1, 13, 28, null);
insert into calendars_lang(id, lang_id, description)
values (2, 1, 'Calendario Regional Madrid');
insert into calendars_lang(id, lang_id, description)
values (2, 2, 'Madrid Regional Calendar');

insert into calendars(id, country_id, community_id, province_id, city_id)
values (3, 1, 13, 28, 1);
insert into calendars_lang(id, lang_id, description)
values (3, 1, 'Calendario Local Madrid');
insert into calendars_lang(id, lang_id, description)
values (3, 2, 'Madrid Local Calendar');

select setval('calendars_id_seq', 14);