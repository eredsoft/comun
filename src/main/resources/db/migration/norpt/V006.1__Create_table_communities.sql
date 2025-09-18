create table communities (
    id smallserial,
    code varchar(255),
    country_id bigint,
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint communities_pk primary key (id),
    constraint communities_country_fk foreign key (country_id) references countries (id)
);