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

alter table livro add column genero varchar(50);

CREATE TABLE autor (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome varchar(100) not null,
    nacionalidade varchar(50)
);

alter table livro add column autor_id bigint references autor(id);


INSERT INTO autor (nome, nacionalidade) VALUES
                                            ('Machado de Assis', 'Brasil'),
                                            ('George Orwell', 'India'),
                                            ('Frank Herbert', 'Estadunidense'),
                                            ('Franz Kafka', 'Imperio Austro-Hungaro');


update livro set autor_id = 4 where id = 25;
UPDATE livro
SET autor_id = 1
WHERE id = 28;

update livro set autor_id = 2 where id = 14;

create table emprestimo (
                            id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            id_livro bigint references livro(id),
                            id_autor bigint references autor(id),
                            data_emprestimo date not null default current_date,
                            data_devolucao date
);

create table leitor (
                        id bigint generated ALWAYS as identity primary key,
                        nome varchar(100) not null,
                        email varchar(50) not null UNIQUE
);


insert into leitor (nome, email) values ('joao silva', 'joao00@gmail.com'),
                                        ('mateus augusto', 'mateus54@gmail.com'),
                                        ('maria alencar', 'maria14@gmail.com'),
                                        ('magda oliveira', 'magda123@gmail.com');