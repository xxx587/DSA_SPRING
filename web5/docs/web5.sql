create table web5_member(
	member_id VARCHAR(30) PRIMARY KEY,
    member_password VARCHAR(100) not null,
    member_name VARCHAR(30) not null,
    email varchar(50),
    phone  varchar(30),
    address varchar(200),
    enabled boolean default 1 check(enabled in (0,1)),
    rolename  varchar(30)
    default 'ROLE_USER'
    check(rolename in ('ROLE_USER','ROLE_ADMIN'))
);
insert
	into web5_member
	(member_id, member_password, member_name,email,phone,address)
VALUES
	('aaa', '1111', '서희연','aaa@aaa','010-1111','부산무역회관');
select * from web5_member;
insert
	into web5_member
	(member_id, member_password, member_name,email,phone,address,rolename)
VALUES
	('bbb', '2222', '서희연222','bbb@bbb','010-2222','부산무역회관','비허용값');
select * from web5_member;

CREATE TABLE web5_board (
	board_num 	int AUTO_INCREMENT PRIMARY KEY,
    title		varchar(1000) NOT NULL,
    contents	text NOT NULL,
    member_id	VARCHAR(30),
    view_count	int DEFAULT 0,
    like_count	int DEFAULT 0,

    create_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT FOREIGN KEY (member_id) REFERENCES web5_member (member_id) on DELETE SET NULL
);


CREATE table web5_reply (
    reply_num int auto_increment primary key,
    board_num int,
    member_id varchar(30),
    contents varchar(2000) not null,
    create_date timestamp default current_timestamp,
    constraint foreign key (board_num)
        references web5_board (board_num) on delete cascade,
    constraint foreign key (member_id)
        references web5_member (member_id) on delete set null
);
