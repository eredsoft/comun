create table communities_lang (
    id smallint,
    lang_id smallint not null,
    description varchar(255),

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint communities_lang_pk primary key (id, lang_id),
    constraint communities_lang_id_fk foreign key (id) references communities(id),
    constraint communities_lang_fk foreign key (lang_id) references language (id)
);