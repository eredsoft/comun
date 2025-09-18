drop view if exists vw_cities;

create or replace view vw_cities as
select c.id,cl.lang_id,c.code,c.province_id,
       c.island_code, c.municipality_code, c.control_digit,
       pl.description as province,
       cl.description
from cities c
join cities_lang cl on cl.id = c.id
left join provinces_lang pl on pl.id = c.province_id and pl.lang_id = cl.lang_id
where c.delete_on is null;