create table cities (
    id serial not null,
    code varchar(255),
    province_id bigint,
    island_code varchar(100),
    municipality_code varchar(100),
    control_digit varchar(100),
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint cities_pk primary key (id),
    constraint cities_provinces_fk foreign key (province_id) references provinces (id)
);
