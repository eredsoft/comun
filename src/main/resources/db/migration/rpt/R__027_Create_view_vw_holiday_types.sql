drop view if exists vw_holiday_types;

create or replace view vw_holiday_types as
select ht.id, htl.lang_id, htl.description
from holiday_types ht, holiday_types_lang htl
where htl.id = ht.id
and ht.delete_on is null;