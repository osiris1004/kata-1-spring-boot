drop table if exists children;
drop table if exists parent;

create table parent (
    id int primary key,
    name varchar,
    description varchar,
    creation_date timestamp,
    update_date timestamp
);

create table children(
    id int primary key,
    child_name varchar,
    age int,
    parent_id int,
    creation_date timestamp,
    update_date timestamp
);

alter table children
add constraint fk_parent_children foreign key (parent_id) references parent(id);
