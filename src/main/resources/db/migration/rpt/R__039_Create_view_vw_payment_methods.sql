drop view if exists vw_payment_methods;

create or replace view vw_payment_methods as (
select pm.id, pml.lang_id, pml.description
from payment_methods pm, payment_methods_lang pml
where pm.delete_on is null and pm.id = pml.id);

