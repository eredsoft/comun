drop view if exists vw_holidays;

create or replace view vw_holidays as
select h.id,
       hl.lang_id,
       h.holiday_type_id,
       htl.description as holiday_type,
       h.holiday_date,
       hl.description
from holidays h,
     holidays_lang hl,
     holiday_types_lang htl
where
    h.delete_on is null
  and hl.id = h.id
  and htl.id = h.holiday_type_id and htl.lang_id = hl.lang_id;