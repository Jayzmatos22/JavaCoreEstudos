INSERT INTO livro (titulo, ano_publicacao) VALUES ('Dom Casmurro', 1899);

INSERT INTO livro (titulo, ano_publicacao) VALUES ('cronicas de narnia', 150),
                                                  ('metafisica', null);

INSERT INTO livro (titulo, ano_publicacao) VALUES
                                               ('O Processo', 1925),
                                               ('O Grande Gatsby', 1925),
                                               ('Capitães da Areia', 1937),
                                               ('A Revolução dos Bichos', 1945),
                                               ('O Apanhador no Campo de Centeio', 1951),
                                               ('Fahrenheit 451', 1953),
                                               ('Grande Sertão: Veredas', 1956),
                                               ('A Sombra do Vento', 2001),
                                               ('A Menina que Roubava Livros', 2005),
                                               ('O Problema dos Três Corpos', 2008);

INSERT INTO livros (titulo, ano_publicacao) VALUES
                                                ('O Código Da Vinci', NULL),
                                                ('A Arte da Guerra', NULL),
                                                ('O Pequeno Príncipe', NULL),
                                                ('Crime e Castigo', NULL),
                                                ('A Metamorfose', NULL),
                                                ('Orgulho e Preconceito', NULL),
                                                ('O Senhor dos Anéis: A Sociedade do Anel', NULL),
                                                ('Memórias Póstumas de Brás Cubas', NULL),
                                                ('As Crônicas de Nárnia', NULL),
                                                ('O Alquimista', NULL);


INSERT INTO emprestimo (id_livro, id_leitor, data_emprestimo, data_devolucao) VALUES
                                                                                  (9,  1, '2026-12-01', '2026-12-10'), -- Leitor 1 (2º emp.), devolvido
                                                                                  (14, 1, '2026-12-15', NULL),         -- Leitor 1 (3º emp.), em aberto
                                                                                  (25, 2, '2026-12-18', '2026-12-22'), -- Livro 25 para o Leitor 2, devolvido
                                                                                  (10, 3, '2026-12-20', NULL);         -- Leitor 3, em aberto

-- Bloco 2: Omitindo data_emprestimo para acionar o DEFAULT current_date (3 registros)
INSERT INTO emprestimo (id_livro, id_leitor, data_devolucao) VALUES
                                                                 (28, 1, NULL),                       -- Leitor 1 (4º emp.), em aberto
                                                                 (11, 2, '2026-12-26'),               -- Leitor 2, devolvido hoje
                                                                 (25, 3, NULL);                       -- Livro 25 para o Leitor 3 (em aberto)

