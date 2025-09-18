drop view if exists vw_communities;

create or replace view vw_communities as
select c.id, cl.lang_id, c.code, c.country_id,
       ccl.description as country,
       cl.description
from communities c
join communities_lang cl on cl.id = c.id
left join countries_lang ccl on ccl.id = c.country_id and ccl.lang_id = cl.lang_id
where c.delete_on is null;