drop view if exists vw_currencies;

create or replace view vw_currencies as
select c.id, cl.lang_id, c.code, c.symbol, cl.description
from currencies c, currencies_lang cl
where c.delete_on is null and cl.id = c.id;