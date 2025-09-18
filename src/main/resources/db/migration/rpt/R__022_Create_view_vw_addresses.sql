drop view if exists vw_addresses;

create or replace view vw_addresses as
select a.id as address_id, a.address, a.number, a.complement, a.postal_code,
       a.city_description, a.other,
       cl.lang_id,
       c.id as country_id, c.alpha2, c.alpha3, c.iso_code, cl.description as country,

       cm.code as community_code, cml.description as community,
       p.code as province_code, pl.description as province,
       ct.code as city_code, ctl.description as city
from
    addresses a,
    countries c, countries_lang cl,
    communities cm, communities_lang cml,
    provinces p, provinces_lang pl,
    cities ct, cities_lang ctl
where c.id = a.country_id
  and cl.id = c.id
  and cm.id =  a.community_id
  and cml.id = cm.id and cml.lang_id = cl.lang_id
  and p.id = a.province_id
  and pl.id = p.id and pl.lang_id = cl.lang_id
  and ct.id = a.city_id
  and ctl.id = ct.id and ctl.lang_id = cl.lang_id
  and a.delete_on is null;