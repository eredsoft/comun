drop view if exists vw_tax_types;

create or replace view vw_tax_types as
select tt.id, ttl.lang_id, tt.code, ttl.name, tt.percentage
from tax_types tt, tax_types_lang ttl
where tt.delete_on is null and tt.id = ttl.id;