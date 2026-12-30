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



SELECT le.nome, li.titulo, e.data_emprestimo
FROM emprestimo e
         INNER JOIN leitor le ON e.id_leitor = le.id
         INNER JOIN livro  li ON e.id_livro  = li.id;

SELECT le.nome, li.titulo, e.data_emprestimo
FROM emprestimo e
         INNER JOIN leitor le ON e.id_leitor = le.id
         INNER JOIN livro  li ON e.id_livro  = li.id;


select le.nome, li.titulo, e.data_emprestimo from emprestimo e
                                                      inner join leitor le on e.id_leitor = le.id
                                                      inner join livro li on e.id_livro = li.id;


select * from emprestimo e where data_devolucao is null;

select count(e.id_leitor) as quantidade, le.nome as nome_leitor from leitor le
                                                                         left join emprestimo e on e.id_leitor = le.id
group by le.nome
ORDER BY count(e.id_leitor);


select li.titulo, count(e.id_livro) as quantidade from emprestimo e
                                                           inner join leitor le on e.id_leitor = le.id
                                                           inner join livro li on li.id = e.id_livro
group by li.titulo
order by quantidade desc
    LIMIT 1;


select le.* from leitor le
                     left join emprestimo e on e.id_leitor = le.id where e.id_leitor is null;

select li.* from livro li
                     left join emprestimo e on e.id_livro = li.id where e.id_livro is null;


select e.*, le.nome from emprestimo e
                             inner join leitor le on le.id = e.id_leitor
where CURRENT_DATE - data_emprestimo > 30 or data_devolucao is null;



SELECT
    e.id AS id_emprestimo,
    le.nome AS nome_leitor,
    li.titulo AS titulo_livro,
    a.nome AS nome_autor
FROM emprestimo e
         inner join leitor le on e.id_leitor = le.id
         inner join livro li on e.id_livro = li.id
         inner join autor a on a.id = li.autor_id;


SELECT nome
FROM autor
WHERE id NOT IN (SELECT autor_id FROM livro);

// se tiver null, vem vazio
SELECT nome
FROM autor
WHERE id NOT IN (
    SELECT autor_id
    FROM livro
    WHERE autor_id IS NOT NULL
);


SELECT a.nome
FROM autor a
WHERE NOT EXISTS (
    SELECT 1 FROM livro l WHERE l.autor_id = a.id
);


// selecione nome do autor qaundo ele não existe
select a.nome
from autor a
where not exists (
    select 1 from livro l where l.autor_id = a.id
);


SELECT l.titulo, l.ano_publicacao
FROM livro l WHERE l.ano_publicacao = (
    SELECT MAX(ano_publicacao) from livro
);



SELECT nome
FROM leitor le
WHERE id IN (
    SELECT id_leitor FROM emprestimo e
    WHERE e.id_leitor = le.id
);