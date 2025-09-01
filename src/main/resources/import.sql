INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('12245000', 'Rua XV de Novembro', 100, 'casa', 'Centro', 'São José dos Campos', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('18080000', 'Av. Brasil', 200, 'Apto 10', 'Vila Hortência', 'Sorocaba', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('14010000', 'Rua Prudente de Moraes', 300, 'Recanto', 'Centro', 'Ribeirão Preto', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('15015000', 'Av. Getúlio Vargas', 400, 'condominio', 'Jardim Estoril', 'São José do Rio Preto', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('19010000', 'Rua Tiradentes', 500, 'morada', 'Centro', 'Presidente Prudente', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('13015000', 'Av. da Saudade', 600, 'vilarejo', 'Vila Santana', 'Campinas', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('17500000', 'Rua São Bento', 700, 'casa', 'Centro', 'Marília', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('13201000', 'Av. Nove de Julho', 800, 'Sala 2', 'Jardim Paulista', 'Jundiaí', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES('13400000', 'Rua Duque de Caxias', 900, 'Flat', 'Centro', 'Piracicaba', 'SP', 'ATIVO');
INSERT INTO tb_endereco (cep, logradouro, numero, complemento, bairro, cidade, estado, status) VALUES ('14801000', 'Av. Independência', 1000, 'Fazenda', 'Vila Tibério', 'Araraquara', 'SP', 'ATIVO');


-- Inserindo dados na tabela tb_cliente
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Luciene Azevedo', 'luciene.azevedo@email.com', '12991112222', 1, 'ATIVO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Marcelo Azevedo', 'marcelo.azevedo@email.com', '15988883333', 2, 'ATIVO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Rodolfo', 'rodolfo@email.com', '16977774444', 3, 'INATIVO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Esdras', 'esdras@email.com', '17966665555', 4, 'ATIVO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Rafael', 'rafael@email.com', '18955556666', 5, 'EXCLUIDO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Mari', 'mari@email.com', '19944447777', 6, 'ATIVO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Endrigo Rodrigues', 'endrigo.rodrigues@email.com', '14933338888', 7, 'INATIVO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Luis Riqueti', 'luis.riqueti@email.com', '11922229999', 8, 'ATIVO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Lucas Vigano', 'lucas.vigano@email.com', '13911110000', 9, 'EXCLUIDO');
INSERT INTO tb_cliente (nome, email, telefone, endereco_id, status) VALUES ('Afonso', 'afonso@email.com', '15900001111', 10, 'ATIVO');

-- Inserindo dados na tabela tb_servicos_prestados
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-14', 150.00, 1, 'PIX', 'Manutenção', 'Limpeza');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-09-01', 100.00, 1, 'DINHEIRO', 'Manutenção', 'Pasta Térmica');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-09-02', 250.00, 1, 'DINHEIRO', 'Troca peça', 'Bateria');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-01', 350.00, 2, 'CARTAO_CREDITO', 'Troca peça', 'HD para SSD');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-13', 400.00, 3, 'CARTAO_CREDITO', 'Manutenção', 'Limpeza e troca de SSD');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-12', 500.00, 3, 'CARTAO_DEBITO', 'Venda', 'Carregador');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-12', 350.00, 2, 'CARTAO_DEBITO', 'Venda', 'Teclado');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-12', 230.00, 5, 'BOLETO', 'Manutenção', 'Limpeza e adição de memória');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-13', 370.00, 5, 'PIX', 'Manutenção', 'Adição de memória');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-16', 100.51, 6, 'BOLETO', 'Manutenção', 'Formatação');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-28', 150.90, 7, 'PIX', 'Manutenção', 'Formatação');
INSERT INTO TB_SERVICOS_PRESTADOS (DATA_SERVICO,VALOR_COBRADO ,CLIENTE_ID ,FORMA_PAGAMENTO ,SERVICO_REALIZADO ,OBSERVACOES ) VALUES ('2025-08-21', 199.99, 8, 'PIX', 'Manutenção', 'Carregador');