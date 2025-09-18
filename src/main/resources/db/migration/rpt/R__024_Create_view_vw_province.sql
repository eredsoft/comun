drop view if exists vw_provinces;

create or replace view vw_provinces as
select p.id, pl.lang_id, p.code, p.community_id,
       ccl.description as community,
       pl.description
from provinces p
join provinces_lang pl on pl.id = p.id
left join communities_lang ccl on ccl.id = p.community_id and ccl.lang_id = pl.lang_id
where p.delete_on is null;