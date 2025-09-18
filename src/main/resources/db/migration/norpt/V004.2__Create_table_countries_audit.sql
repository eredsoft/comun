create table countries_audit (
     id smallint not null,
     revision_id bigint not null,
     revision_type integer not null,
     alpha2 varchar(10),
     alpha3 varchar(10),
     iso_code varchar(15),
     description varchar(255),
     delete_by varchar(100),
     delete_on timestamp,

     created_by varchar(100),
     created_on timestamp,
     updated_by varchar(100),
     updated_on timestamp,
     constraint countries_audit_pk primary key (id, revision_id)
);