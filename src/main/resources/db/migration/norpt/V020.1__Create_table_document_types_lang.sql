create table document_types_lang (
    id smallint not null,
    lang_id smallint not null,
    description varchar(255),
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint document_types_lang_pk primary key (id, lang_id),
    constraint document_types_lang_id_fk foreign key (id) references document_types(id),
    constraint document_types_lang_fk foreign key (lang_id) references language (id)
);