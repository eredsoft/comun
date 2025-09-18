create table tax_types_audit (
    id smallint not null,
    percentage numeric(5,2) not null,

    revision_id bigint not null,
    revision_type integer not null,

    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,

    updated_by varchar(100),
    updated_on timestamp,

    constraint tax_types_audit_pk primary key (id, revision_id)
);