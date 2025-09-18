create table provinces (
    id smallserial,
    code varchar(255),
    community_id bigint,
    delete_by varchar(100),
    delete_on timestamp,

    created_by varchar(100),
    created_on timestamp,
    updated_by varchar(100),
    updated_on timestamp,
    constraint provinces_pk primary key (id),
    constraint provinces_community_fk foreign key (community_id) references communities (id)
);