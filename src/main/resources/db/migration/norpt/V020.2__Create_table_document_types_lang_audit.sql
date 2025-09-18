create table document_types_lang_audit (
    id smallint not null,
    revision_id bigint not null,
    revision_type integer not null,
    lang_id smallint not null,
    description varchar(255),
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint document_types_lang_audit_pk primary key (id, lang_id, revision_id)
);