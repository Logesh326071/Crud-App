create database crud_app;

create table employee(emp_id int primary key auto_increment,
emp_name varchar(100) not null,
emp_email varchar(50) not null unique,
emp_city varchar(100) not null,
emp_mobile_no varchar(10) not null unique,
emp_gender enum('male','female') not null,
emp_blood_group enum('A+',
        'A-',
        'B+',
        'B-',
        'O+',
        'O-',
        'AB+',
        'AB-') not null,
emp_dept enum('Fabric Preparation',
        'Dyeing',
        'Rinsing',
        'Finishing',
        'Quality Control',
        'Packing') not null,
emp_salary double not null
)auto_increment=25001;

