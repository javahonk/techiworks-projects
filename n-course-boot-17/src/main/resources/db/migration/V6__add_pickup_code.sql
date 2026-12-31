alter table repair add column pickup_code varchar(12);
alter table repair add constraint repair_pickup_code unique (pickup_code);
