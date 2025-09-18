create table tax_types (
    id smallserial not null,
    percentage numeric(5,2) not null,

    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,

    updated_by varchar(100),
    updated_on timestamp,

    constraint tax_types_pk primary key (id)
);