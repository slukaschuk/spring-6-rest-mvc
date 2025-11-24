drop table if exists beer_audit;

CREATE TABLE `beer_audit`
(
    audit_id            varchar(36) NOT NULL,
    id                  varchar(36) NOT NULL,
    beer_name           varchar(50) not null,
    beer_style          smallint,
    upc                 varchar(255) not null,
    quantity_on_hand    integer,
    price               decimal(38,2) not null,
    created_date        datetime(6)  DEFAULT NULL,
    update_date         datetime(6)  DEFAULT NULL,
    create_date_audit   datetime(6)  DEFAULT NULL,
    principal_name      varchar(255)  DEFAULT NULL,
    audit_event_type    varchar(255)  DEFAULT NULL
    version            bigint       DEFAULT NULL,
    PRIMARY KEY (audit_id)
) ENGINE = InnoDB;