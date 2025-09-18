drop view if exists vw_document_types;

create or replace view vw_document_types as
select dt.id, dtl.lang_id, dtl.description
from document_types dt, document_types_lang dtl
where dt.delete_on is null and dtl.id = dt.id;