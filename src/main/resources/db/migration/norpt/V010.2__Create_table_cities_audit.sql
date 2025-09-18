create table cities_audit (
    id smallint,
    revision_id bigint not null,
    revision_type integer not null,
    code varchar(255),
    province_id bigint,
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint cities_audit_pk primary key (id, revision_id)
);