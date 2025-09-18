create table holiday_types_audit (
    id smallint not null,
    revision_id bigint not null,
    revision_type integer not null,
    deducts_days boolean,
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint holiday_types_audit_pk primary key (id, revision_id)
);