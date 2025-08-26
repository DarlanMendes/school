-- Inserindo turmas
INSERT INTO tb_classroom (id, name)
VALUES ('550e8400-e29b-41d4-a716-446655440000', '1 Ano A');

INSERT INTO tb_classroom (id, name)
VALUES ('660e8400-e29b-41d4-a716-446655440000', '2 Ano B');

-- Inserindo alunos
INSERT INTO tb_student (id, name, email, phone, classroom_id)
VALUES ('770e8400-e29b-41d4-a716-446655440000', 'João Silva', 'joao@email.com', '11999999999', '550e8400-e29b-41d4-a716-446655440000');

INSERT INTO tb_student (id, name, email, phone, classroom_id)
VALUES ('880e8400-e29b-41d4-a716-446655440000', 'Maria Souza', 'maria@email.com', '11988888888', '550e8400-e29b-41d4-a716-446655440000');

INSERT INTO tb_student (id, name, email, phone, classroom_id)
VALUES ('990e8400-e29b-41d4-a716-446655440000', 'Carlos Pereira', 'carlos@email.com', '11977777777', '660e8400-e29b-41d4-a716-446655440000');
