-- ISO 4217 Núm. 978 EUR € Euro
insert into currencies(id, code, symbol)
values (1, 'EUR', '€');
insert into currencies_lang (id, lang_id, description)
values (1, 1, 'Euro');
insert into currencies_lang (id, lang_id, description)
values (1, 2, 'Euro');
-- SELECT setval('currencies_id_seq', 1);

-- ISO 4217 Núm. 840 USD $ Dólar estadounidense
insert into currencies(id, code, symbol)
values (2, 'USD', '$');
insert into currencies_lang (id, lang_id, description)
values (2, 1, 'Dólar');
insert into currencies_lang (id, lang_id, description)
values (2, 2, 'Dollar');
SELECT setval('currencies_id_seq', 2);