create table tax_types_lang (
    id smallserial not null,
    name varchar(255) not null,

    lang_id smallint not null,
    description varchar(255),

    created_by varchar(100),
    created_on timestamp,

    updated_by varchar(100),
    updated_on timestamp,

    constraint tax_types_lang_pk primary key (id, lang_id),
    constraint tax_types_lang_id_fk foreign key (id) references tax_types(id),
    constraint tax_types_lang_lang_fk foreign key (lang_id) references language (id)
);