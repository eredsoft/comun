create sequence revision_info_seq
    start with 1   -- el número inicial de la secuencia
    increment by 50 -- el incremento entre valores de la secuencia
    no minvalue    -- sin valor mínimo
    no maxvalue    -- sin valor máximo (puede crecer indefinidamente)
    cache 1;