create table payment_methods (
    id smallserial,
    delete_by  varchar(100),
    delete_on  timestamp,
    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint payment_methods_pk primary key (id)
);
