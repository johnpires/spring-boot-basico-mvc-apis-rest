-- Dados iniciais para desenvolvimento
-- Executado automaticamente ao iniciar a aplicação

INSERT INTO tarefas (titulo, descricao, prioridade, concluida, criada_em) VALUES
('Estudar Spring Boot', 'Completar todos os módulos do curso no DestinoDev', 'ALTA', false, NOW()),
('Criar portfólio GitHub', 'Subir os projetos do curso no repositório', 'ALTA', false, NOW()),
('Aprender JPA', 'Praticar queries com Spring Data JPA', 'MEDIA', false, NOW()),
('Configurar ambiente', 'Instalar JDK 17, Maven e IntelliJ IDEA', 'BAIXA', true, NOW()),
('Ler documentação Spring', 'Ler docs de Spring MVC e Spring Data', 'MEDIA', false, NOW());
