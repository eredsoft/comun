create table calendars_detail (
    id smallserial not null,
    year integer,
    calendar_id bigint,
    holiday_id bigint,
    country_id bigint,
    community_id bigint,
    province_id bigint,
    city_id bigint,
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint calendars_details_pk primary key (id),
    constraint calendars_details_country_id_fk foreign key (country_id) references countries (id),
    constraint calendars_details_community_id_fk foreign key (community_id) references communities (id),
    constraint calendars_details_province_id_fk foreign key (province_id) references provinces (id),
    constraint calendars_details_city_id_fk foreign key (city_id) references cities (id),
    constraint calendars_details_calendars_id_fk foreign key (calendar_id) references calendars (id),
    constraint calendars_details_holiday_id_fk foreign key (holiday_id) references holidays (id)
);