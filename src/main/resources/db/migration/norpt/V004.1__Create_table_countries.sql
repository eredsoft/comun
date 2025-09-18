create table countries (
    id smallserial not null,
    alpha2 varchar(10),
    alpha3 varchar(10),
    iso_code varchar(15),
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint countries_pk primary key (id)
);