insert into payment_methods(id) values (1);
insert into payment_methods(id) values (2);
insert into payment_methods(id) values (3);
insert into payment_methods(id) values (4);
insert into payment_methods(id) values (5);

INSERT INTO payment_methods_lang (id,lang_id,description,created_by,created_on,updated_by,updated_on)
VALUES
    (1,1,'Cheque','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:28:16.391','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:28:16.391'),
    (2,1,'Tarjeta de Crédito','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:27:56.92','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:27:56.92'),
    (3,1,'Tarjeta de Débito','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:29:25.586','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:29:25.586'),
    (4,1,'Bizum','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:28:15.138','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:28:15.138'),
    (5,1,'Efectivo','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:29:40.856','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:29:40.856');

INSERT INTO payment_methods_lang (id,lang_id,description,created_by,created_on,updated_by,updated_on)
VALUES
    (1,2,'Check','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:28:16.391','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:28:16.391'),
    (2,2,'Credit Card','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:27:56.92','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:27:56.92'),
    (3,2,'Debit Card','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:29:25.586','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:29:25.586'),
    (4,2,'Bizum','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:28:15.138','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:28:15.138'),
    (5,2,'Cash','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:29:40.856','c5e1652e-8cd8-40b6-8342-0cfc823e063e','2024-11-07 13:29:40.856');

select setval('payment_methods_id_seq', 5);