create table holiday_types (
    id smallserial not null,
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint holiday_types_pk primary key (id)
);