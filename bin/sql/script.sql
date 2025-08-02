CREATE database db_project_employees;

USE db_employees;

CREATE TABLE adress(
	id				char(36)		primary key,
	street			varchar(100) 	not null,
	number			varchar(15)		not null,
	adressDetails	varchar(50)		not null,
	neighborhood	varchar(50)		not null,
	city			varchar(50)		not null,
	state			varchar(25)		not null,
	cep				varchar(10)		not null
    );

CREATE table employees (
	id				char(36)		primary key,
	name			varchar(100)	not null,
	cpf				varchar(14)		not null unique,
	dateAdmission 	date 			not null,
	adress_id		char(36),
	foreign key(adress_id) references adress(id)
);

