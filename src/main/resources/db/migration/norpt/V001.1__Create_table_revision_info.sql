create table revision_info (
    revision_id bigserial not null,
    rev_timestamp bigint not null,
    user_id varchar(100),
    constraint revision_info_pk primary key (revision_id)
);
