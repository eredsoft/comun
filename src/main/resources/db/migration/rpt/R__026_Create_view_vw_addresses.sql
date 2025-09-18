drop view if exists vw_addresses;

create or replace view vw_addresses as
select
    a.id, cl.lang_id, a.address, a.number, a.complement, a.postal_code,
    a.country_id, cl.description as country,
    a.community_id, cml.description as community,
    a.province_id, pl.description as province,
    a.city_id, ctl.description as city,
    a.city_description, a.other

from addresses a
    join countries_lang cl on cl.id = a.country_id
    left join communities_lang cml on cml.id = a.community_id and cml.lang_id = cl.lang_id
    left join provinces_lang pl on pl.id = a.province_id and pl.lang_id = cl.lang_id
    left join cities_lang ctl on ctl.id = a.city_id and ctl.lang_id = cl.lang_id
where a.delete_on is null;