select * from livro;

select titulo from livro;

select * from livro where ano_publicacao < 1950;
select * from livro where ano_publicacao IS NULL;
select * from livro where ano_publicacao IS NOT NULL;
select * from livro where ano_publicacao < 1900 OR ano_publicacao IS NULL;
select * from livro where id = 2;


select count(*) as total from livro;
select count(ano_publicacao) as com_ano from livro;
select count(*) - count(ano_publicacao) as sem_ano from livro;

select count(*) as com_ano from livro where ano_publicacao is not null;

select count(*) as sem_ano from livro where ano_publicacao is null;

SELECT
    MIN(ano_publicacao) AS mais_antigo,
    MAX(ano_publicacao) AS mais_novo
FROM livro;

select round(avg(ano_publicacao), 1) as media from livro;

select count(*) as quantos_a from livro where titulo ilike '%a%';



SELECT genero, COUNT(*) AS quantidade
FROM livro
GROUP BY genero;


select genero, count(*) as qtd from livro group by genero having count(*) = 7;


select genero, count(*) as qtd from livro group by genero having count(*) = 7;


select genero, count(*) from livro group by genero;
select genero, count(*) from livro group by genero order by count(*) desc;

select genero, MIN(ano_publicacao) from livro group by genero;

select genero, round(avg(ano_publicacao)) from livro group by genero;

select distinct genero from livro group by genero having count(*) > 1;

select genero, count(*) from livro where ano_publicacao > 1900 group by genero;