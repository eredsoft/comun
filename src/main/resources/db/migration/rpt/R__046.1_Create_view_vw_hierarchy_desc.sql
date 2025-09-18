create or replace view vw_hierarchy_descriptions as (
select
    cil.id as city_id,
    cil.description as city_name,
    pl.description as province_name,
    col.description as community_name,
    cl.description as country_name,
    cil.lang_id
from
    cities ci,
    cities_lang cil,
    provinces p,
    provinces_lang pl,
    communities co,
    communities_lang col,
    countries c,
    countries_lang cl
where
    ci.id = cil.id
  and ci.province_id = p.id
  and p.id = pl.id
  and pl.lang_id = cil.lang_id
  and p.community_id = co.id
  and co.id = col.id
  and col.lang_id = cil.lang_id
  and co.country_id = c.id
  and c.id = cl.id
  and cl.lang_id = cil.lang_id
  and ci.delete_on is null
  and p.delete_on is null
  and co.delete_on is null
  and c.delete_on is null);