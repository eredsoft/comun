/*drop view if exists vw_countries;

create or replace view vw_countries as
(select c.id as country_id, cl.lang_id as lang_id,
        c.alpha2, c.alpha3, c.iso_code, cl.description as country,
        cm.id as community_id, cm.code as community_code, cml.description as community,
        p.id as province_id, p.code as province_code, pl.description as province,
        ct.id as city_id, ct.code as city_code, ctl.description as city
from countries c, countries_lang cl,
     communities cm, communities_lang cml,
     provinces p, provinces_lang pl,
     cities ct, cities_lang ctl
where cl.id = c.id
  and cm.country_id = c.id
  and cml.id = cm.id
  and cml.lang_id = cl.lang_id
  and p.community_id = cm.id
  and pl.id = p.id
  and pl.lang_id = cl.lang_id
  and ct.province_id = p.id
  and ctl.id = ct.id
  and ctl.lang_id = cl.lang_id
    and c.delete_on is null
    and cm.delete_on is null
    and p.delete_on is null
    and ct.delete_on is null);*/