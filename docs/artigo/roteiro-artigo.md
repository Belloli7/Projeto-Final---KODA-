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

## Delimitação do relato acadêmico (revisão 05/11/2026)

- Descrever a **interface React como catálogo integrado** com capas locais e a aplicação Java/Spring Boot como **API com cadastro, JWT, pedidos, pagamento e biblioteca**. Não afirmar que essas operações possuem telas web.
- Descrever **RF09 como funcionalidade administrativa originalmente proposta e não implementada**, limitando a rota ADMIN existente à conferência de permissão.
- Descrever **RF10 como relatórios SQL executáveis em DBeaver/psql**, sem painel ou endpoint.
- Explicar que o diagrama de casos de uso e os diagramas de compra preservam **modelos conceituais da etapa de Engenharia de Software I**; as limitações estão documentadas em [requisitos](../requisitos.md) e [casos de uso](../casos-de-uso.md).
- Em Banco de Dados II, citar os testes **relatados pela equipe** e suas capturas reais, sem insinuar que o assistente os executou novamente.
- A professora de Programação II, conforme informação da equipe, admite **interface simples e foco no backend**. Não transformar essa informação em aprovação formal de todos os critérios.
- A conclusão deve relatar resultados reais e limitações; **não inventar** referências acadêmicas, dados, reuniões Kanban ou testes.
- O artigo completo em Markdown no README principal **ainda precisa ser redigido e aprovado pela equipe**, com modelo UNOESC e orientações ABNT; este roteiro não é o artigo final.
