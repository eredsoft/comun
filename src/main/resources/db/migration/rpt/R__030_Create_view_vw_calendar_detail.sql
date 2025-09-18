drop view if exists vw_calendar_detail;

create or replace view vw_calendar_detail as
select cd.id,
       cl.lang_id,
       cd.year,
       cd.calendar_id, cl.description as calendar,
       cd.holiday_id, hl.description as holiday,
       h.holiday_type_id, htl.description as holiday_type,
       cd.country_id, col.description as country,
       cd.community_id, cml.description as community,
       cd.province_id, pl.description as province,
       cd.city_id, ctl.description as city
from calendars_detail cd
         join calendars_lang cl on cl.id = cd.calendar_id
         left join holidays h on cd.holiday_id = h.id
         left join holidays_lang hl on hl.id = cd.holiday_id and hl.lang_id = cl.lang_id
         left join holiday_types_lang htl on htl.id = h.holiday_type_id and htl.lang_id = cl.lang_id
         left join countries_lang col on col.id = cd.country_id and col.lang_id = cl.lang_id
         left join communities_lang cml on cml.id = cd.community_id and cml.lang_id = cl.lang_id
         left join provinces_lang pl on pl.id = cd.province_id and pl.lang_id = cl.lang_id
         left join cities_lang ctl on ctl.id = cd.city_id and ctl.lang_id = cl.lang_id
where cd.delete_on is null;