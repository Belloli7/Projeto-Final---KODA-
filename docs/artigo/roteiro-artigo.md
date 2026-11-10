# Artigo acadêmico — roteiro de preenchimento

> **Pendente:** aplicar o modelo oficial da UNOESC disponibilizado na trilha de aprendizagem e cumprir normas metodológicas ABNT. Este roteiro NÃO substitui o modelo fornecido pelos professores.

## Estrutura sugerida
1. Título, autores, resumo e palavras-chave conforme modelo.
2. Introdução: problema, justificativa e objetivos.
3. Modelo de negócio e requisitos do KODA.
4. Tecnologias e processo de desenvolvimento.
5. Diagramas UML (casos de uso, sequência, atividade, estados e classes).
6. Modelo lógico relacional normalizado e dicionário de dados.
7. Scripts de criação da base, índices, constraints e views.
8. Procedures, triggers, perfis, privilégios e evidências de execução.
9. Consultas SQL dos relatórios com JOINs e views, com resultados.
10. Telas reais do sistema, com capturas e legendas.
11. Backup/restore com evidências de teste.
12. Resultados, dificuldades e conclusões.
13. Referências bibliográficas.

A documentação deste repositório fornece material-base. Inclua somente resultados realmente executados, imagens reais e verificações realizadas.

## Delimitação do relato acadêmico (revisão 09/11/2026)

- Descrever a **interface React atual** com catálogo, capas, pesquisa, filtros, detalhes, cadastro/login, carrinho, pedidos, boleto demonstrativo, pagamento fictício, histórico, biblioteca e edição de nome/nickname; todas essas funções de aplicação consomem a API Java/Spring Boot e o PostgreSQL. Distinguir o que foi confirmado por testes locais relatados pela equipe do que está comprovado por capturas já publicadas.
- Descrever **RF09 como verificação de acesso administrativo**, realizada na rota `GET /api/admin/status`.
- Descrever **RF10 como relatórios SQL executáveis em DBeaver/psql**.
- Apresentar os **cinco diagramas UML** com as explicações atualizadas. Os de sequência e atividades representam o **cenário específico de criação de pedido e pagamento**: o React aciona duas requisições HTTP separadas, e o boleto é somente uma visualização fictícia, sem cobrança real. A edição de perfil é um complemento documentado, não uma etapa desse fluxo. Consulte [requisitos](../requisitos.md) e [casos de uso](../casos-de-uso.md).
- Em Banco de Dados II, citar os testes **relatados pela equipe** e suas capturas reais, sem insinuar que o assistente os executou novamente.
- A professora de Programação II, conforme informação da equipe, admite **interface simples e foco no backend**. Não transformar essa informação em aprovação formal de todos os critérios.
- Registrar que a equipe informou testes locais de catálogo, compra, boleto simulado e biblioteca em 09/11/2026, mas as capturas publicadas anteriormente mostram sobretudo o catálogo antigo e testes da API/SQL; não transformar relatos em evidências visuais inexistentes.
- A conclusão deve relatar resultados reais e limitações; **não inventar** referências acadêmicas, dados, reuniões Kanban ou testes.
- O artigo completo em Markdown no README principal **ainda precisa ser redigido e aprovado pela equipe**, com modelo UNOESC e orientações ABNT; este roteiro não é o artigo final.
