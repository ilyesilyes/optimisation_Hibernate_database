create sequence hibernate_sequence;

create table geo_class
(
    id          int8       not null,
    name        varchar(1) not null unique,
    description varchar(255),
    primary key (id)
);

create table geo_code
(
    id          int8         not null,
    code        varchar(10) not null unique,
    label       varchar(255),
    description varchar(255),
    geo_class_id    int8         not null,
    primary key (id)
);

alter table geo_code
    add constraint fk_geo_class foreign key (geo_class_id) references geo_class;

create table geo_place
(
    id         int8         not null,
    uid        int4         not null,
    name       varchar(255) not null,
    country    varchar(2),
    population int8,
    elevation  int4,
    code_id    int8,
    primary key (id)
);

alter table geo_place
    add constraint fk_geo_code foreign key (code_id) references geo_code;