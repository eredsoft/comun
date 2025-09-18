drop view if exists vw_gender;

create or replace view vw_gender as
select g.id, gl.lang_id, gl.description
from gender g, gender_lang gl
where g.delete_on is null and g.id = gl.id;