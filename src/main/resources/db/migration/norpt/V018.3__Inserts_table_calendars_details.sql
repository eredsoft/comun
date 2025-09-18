insert into calendars_detail(id, year, calendar_id, holiday_id,
                             country_id, community_id, province_id, city_id)
values (1, null, 1, 1, 1, null, null, null);
select * from calendars_detail;
insert into calendars_detail(id, year, calendar_id, holiday_id,
                             country_id, community_id, province_id, city_id)
values (2, 2024, 1, 2, 1, 1, null, null);
insert into calendars_detail(id, year, calendar_id, holiday_id,
                             country_id, community_id, province_id, city_id)
values (3, 2023, 2, 3, 1, 1, null, null);

select setval('calendars_detail_id_seq', 3);