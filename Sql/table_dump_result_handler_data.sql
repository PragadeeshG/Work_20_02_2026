create table if not exists table_dump_result_handler_data(
table_dump_rec_code varchar(255) not null,
table_dump_rec_name varchar(255) null,
bash_enabled varchar(255) null,
tanium_client varchar(255) null,
short_description varchar(255) null,
multi_table_dump_result_handler_option varchar(255) null,
table_dump_rec_params varchar(255) null,
watch_service_version Integer null,
launch_environment varchar(255) null,
vm_properties varchar(255) null,
status varchar(255) null,
constraint table_dump_result_handler_data_pk primary key(table_dump_rec_code));