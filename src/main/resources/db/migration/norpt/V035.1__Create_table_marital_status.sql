create table marital_status (
    id smallserial not null,
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint marital_status_pk primary key (id)
);