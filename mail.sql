create database mail;
use mail;
select database();
create table users(
id int primary key auto_increment,
email varchar(100),
password varchar(100),
name varchar(100)
);
select * from users;

create table mails(
id int primary key auto_increment,
sender int,
receiver int,
subject varchar(255),
msg text,
time timestamp default current_timestamp ,
seen boolean,
foreign key (sender) references users(id),
foreign key (receiver) references users(id)
);
select * from mails;
drop table mails;
