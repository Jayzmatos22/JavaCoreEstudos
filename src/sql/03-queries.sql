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


select livro.titulo, autor.nome from livro inner join autor on livro.autor_id = autor.id;

select l.livro, a.autor from livro inner join autor a on l.autor_id = a.id;

select l.titulo as titulo_livro, a.nome as nome_autor from livro l inner join autor a on l.autor_id = a.id;

select l.titulo, a.nome from livro l left join autor a on l.autor_id = a.id;

select a.nome as nome_autor, l.titulo as titulo_livro from autor a left join livro l on a.id = l.autor_id;

select livro.titulo from livro where livro.autor_id IS NULL;

select * from autor as a left join livro l on a.id = l.autor_id where l.autor_id IS NULL;

select a.nome, count(l.autor_id) as total_livros from autor as a left join livro l on l.autor_id = a.id group by a.nome;

select * from livro as l inner join autor a on l.autor_id = a.id where a.nacionalidade = 'India' order by ano_publicacao;