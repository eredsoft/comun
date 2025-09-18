create table language_audit (
    id smallint not null,
    revision_id bigint not null,
    revision_type integer not null,
    code varchar(100),
    locale varchar(100),
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint language_audit_pk primary key (id, revision_id)
);