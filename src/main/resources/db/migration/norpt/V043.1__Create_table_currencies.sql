create table currencies (
    id smallserial not null,
    code varchar(20),
    symbol varchar(10),
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint currencies_pk primary key (id)
);