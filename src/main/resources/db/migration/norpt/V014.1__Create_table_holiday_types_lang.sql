create table holiday_types_lang (
    id smallint not null,
    lang_id smallint not null,
    description varchar(255),

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint holiday_types_lang_pk primary key (id, lang_id),
    constraint holiday_types_lang_id_fk foreign key (id) references holiday_types(id),
    constraint holiday_types_lang_fk foreign key (lang_id) references language (id)
);