create table calendars_detail_audit (
    id smallint not null,
    revision_id bigint not null,
    revision_type integer not null,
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
    constraint calendars_details_audit_pk primary key (id, revision_id)
);