create table holidays_lang (
    id smallint not null,
    lang_id smallint not null,
    description varchar(255),

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint holidays_lang_pk primary key (id, lang_id),
    constraint holidays_lang_lang_id_fk foreign key (id) references holidays(id),
    constraint holidays_lang_lang_fk foreign key (lang_id) references language (id)
);