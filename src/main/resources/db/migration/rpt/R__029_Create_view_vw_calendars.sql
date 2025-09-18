drop view if exists vw_calendars;

create or replace view vw_calendars as
select c.id,
       cl.lang_id,
       c.country_id, col.description as country,
       c.community_id, cml.description as community,
       c.province_id, pl.description as province,
       c.city_id, ctl.description as city,
       cl.description
from calendars c
         join calendars_lang cl on cl.id = c.id
         left join countries_lang col on col.id = c.country_id and col.lang_id = cl.lang_id
         left join communities_lang cml on cml.id = c.community_id and cml.lang_id = cl.lang_id
         left join provinces_lang pl on pl.id = c.province_id and pl.lang_id = cl.lang_id
         left join cities_lang ctl on ctl.id = c.city_id and ctl.lang_id = cl.lang_id
where c.delete_on is null;