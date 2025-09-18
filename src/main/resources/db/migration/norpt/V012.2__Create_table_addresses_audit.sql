create table addresses_audit(
    id bigint not null,
    revision_id bigint not null,
    revision_type integer not null,
    address varchar(255),
    number varchar(50),
    complement varchar(255),
    postal_code varchar(20),
    country_id bigint,
    community_id bigint,
    province_id bigint,
    city_id bigint,
    city_description varchar(255),
    other varchar(255),
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint addresses_audit_pk primary key (id, revision_id)
);