drop view if exists vw_countries;

create or replace view vw_countries as
select c.id, cl.lang_id, c.alpha2, c.alpha3, c.iso_code, cl.description
from countries c, countries_lang cl
where c.delete_on is null and cl.id = c.id;