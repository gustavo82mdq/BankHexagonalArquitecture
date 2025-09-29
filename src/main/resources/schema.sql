create table if not exists holder
(
    id                   bigint primary key generated always as identity,
    tax_identifier_type  varchar(20),
    tax_identifier_value varchar(20),
    name                 varchar(100) not null,
    last_name            varchar(100) not null,
    unique (tax_identifier_type, tax_identifier_value)
);

create table if not exists account
(
    id       uuid primary key,
    holer_id bigint not null,
    balance  float  not null,
    foreign key (holer_id) references holder (id)
);

create table if not exists transfer
(
    id              uuid primary key,
    from_account_id uuid        not null,
    to_account_id   uuid        not null,
    amount          float       not null,
    status          varchar(20) not null,
    updated_at      timestamp   not null,
    foreign key (from_account_id) references account (id),
    foreign key (to_account_id) references account (id)
);