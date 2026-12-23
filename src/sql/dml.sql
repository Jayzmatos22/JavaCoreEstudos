update livro set ano_publicacao = 1950 where titulo = 'As Crônicas de Nárnia';
update livro set ano_publicacao = 2012 where id = 30;
update livro set ano_publicacao = 2000, titulo = 'update' where id = 8;
delete from livro where id = 1;

BEGIN;
DELETE FROM livro where ano_publicacao is null;
SELECT * FROM livro where ano_publicacao is null;
ROLLBACK;