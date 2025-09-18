drop view if exists vw_languages;

create or replace view vw_languages as
select l.id, l.code, l.locale, ll.lang_id, ll.description
from language l, language_lang ll
where l.id = ll.id
and l.delete_on is null;