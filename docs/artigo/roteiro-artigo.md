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

## Delimitação do relato acadêmico (atualizada em 11/11/2026)

- Descrever a **interface React atual** com catálogo, capas, pesquisa, filtros, detalhes, cadastro/login, carrinho, pedidos, boleto demonstrativo, pagamento fictício, histórico, biblioteca e edição de nome/nickname; todas essas funções de aplicação consomem a API Java/Spring Boot e o PostgreSQL. Distinguir os testes que realizamos localmente das etapas comprovadas por capturas já publicadas.
- Descrever **RF09 como verificação de acesso administrativo**, realizada na rota `GET /api/admin/status`, e **RF14** como cadastro, edição e desativação lógica de jogos pelo ADMIN, sem exclusão física.
- Descrever **RF10 como relatórios SQL executáveis em DBeaver/psql**, e **RF13** como cancelamento de pedido `ABERTO` pelo titular.
- Apresentar os **cinco diagramas UML** com as explicações atualizadas. Os de sequência e atividades representam o **cenário específico de criação de pedido e pagamento**: o React aciona duas requisições HTTP separadas, e o boleto é somente uma visualização fictícia, sem cobrança real. A edição de perfil é um complemento documentado, não uma etapa desse fluxo. Consulte [requisitos](../requisitos.md) e [casos de uso](../casos-de-uso.md).
- Em Banco de Dados II, apresentar os testes **que realizamos localmente** e suas capturas reais, sem afirmar que foram repetidos em outra execução.
- Conforme a orientação que recebemos da professora de Programação II, é aceitável uma **interface simples com foco no backend**. Não transformar essa informação em aprovação formal de todos os critérios.
- Registrar os testes locais e as [oito capturas atuais da interface publicadas em 11/11/2026](../evidencias/koda-interface-2026-11-11/README.md), além das evidências anteriores de API e PostgreSQL. Diferenciar os estados visuais demonstrados pelas imagens dos resultados das rotas e do banco, sem inventar testes ou capturas adicionais.
- A conclusão deve relatar resultados reais e limitações; **não inventar** referências acadêmicas, dados, reuniões Kanban ou testes.
- A versão completa do texto acadêmico já foi redigida em [ARTIGO-KODA.md](ARTIGO-KODA.md), contemplando a edição de jogos (script 16), o modelo relacional de **nove tabelas e 48 colunas**, o histórico dos nove testes sobre 47 colunas e **24 testes Java aprovados** em 16/11/2026. O JavaDoc atualizado também foi publicado. A adequação ao modelo oficial UNOESC/ABNT e a eventual integração do artigo ao README principal **permanecem etapas separadas e não foram realizadas nesta revisão**.
