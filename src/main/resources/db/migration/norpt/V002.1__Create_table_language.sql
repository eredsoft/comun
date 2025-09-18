create table language (
    id smallserial not null,
    code varchar(100),
    locale varchar(100),
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint language_pk primary key (id)
);