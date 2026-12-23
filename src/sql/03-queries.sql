select * from livro;

select titulo from livro;

select * from livro where ano_publicacao < 1950;
select * from livro where ano_publicacao IS NULL;
select * from livro where ano_publicacao IS NOT NULL;
select * from livro where ano_publicacao < 1900 OR ano_publicacao IS NULL;
select * from livro where id = 2;