create database atmsimulationsystem;

show databases;

use atmsimulationsystem;

create table signup(formno varchar(20), name varchar(20), father_name varchar(20), dob varchar(20), gender varchar(20), email varchar(50), marital_status varchar(20), address varchar(20), city varchar(20), pincode varchar(20), state varchar(20));

show tables;

select * from signup;

create table signuptwo(
    formno varchar(20),
    religion varchar(20),
    category varchar(20),
    income varchar(20),
    education varchar(20),
    occupation varchar(20),
    pan varchar(20),
    aadhar varchar(20),
    senior_citizen varchar(5),
    existing_account varchar(5)
);

show tables;

select * from signup;
select * from signuptwo;

create table signupthree(
    formno varchar(20),
    account_type varchar(20),
    card_number varchar(20),
    pin varchar(10),
    facility varchar(100)
);

select * from signupthree;

select card_number, pin from signupthree;

