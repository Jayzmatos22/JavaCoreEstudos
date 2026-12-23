CREATE DATABASE estudos
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'en_US.utf8'
    LC_CTYPE = 'en_US.utf8'
    LOCALE_PROVIDER = 'libc'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;

use estudos;


CREATE TABLE livro (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       titulo VARCHAR(150) NOT NULL,
                       ano_publicacao INT
);