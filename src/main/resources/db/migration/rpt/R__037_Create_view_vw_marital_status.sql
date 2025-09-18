drop view if exists vw_marital_status;

create or replace view vw_marital_status as
select ms.id, msl.lang_id, msl.description
from marital_status ms, marital_status_lang msl
where ms.delete_on is null and ms.id = msl.id;

