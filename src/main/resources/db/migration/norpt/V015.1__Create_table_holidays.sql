create table holidays (
    id smallserial not null,
    holiday_date date,
    holiday_type_id bigint not null,
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint holidays_pk primary key (id),
    constraint holidays_holiday_type_id_fk foreign key (holiday_type_id) references holiday_types (id)
);