create table users(username varchar(50) not null primary key,password varchar(500) not null,enabled boolean not null);
create table authorities (username varchar(50) not null,authority varchar(50) not null,constraint fk_authorities_users foreign key(username) references users(username));
create unique index ix_auth_username on authorities (username,authority);


insert into users values ('dev','$2a$12$SSPxC.S/ONY6zuamb0cPY.8br4T/79ol4aHtl5SJXdYJkLl9RJNgi',true);
insert into authorities values('dev','read')
insert into authorities values('admin','execute');


CREATE TABLE CUSTOMER (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    pwd VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);