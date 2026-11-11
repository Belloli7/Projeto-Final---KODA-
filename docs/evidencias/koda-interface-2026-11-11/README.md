# Capturas da interface KODA — 11/11/2026

Oito capturas reais enviadas pela equipe durante os testes locais do sistema React/Spring Boot em `localhost:8080`, disponibilizadas para documentação e demonstração acadêmica. **PIX, boleto e pagamento são exclusivamente simulados**, sem cobrança real. O nome pessoal exibido na área administrativa foi ocultado na versão publicada.

| Nº | Tela | O que a captura demonstra |
|---:|---|---|
| 1 | [Catálogo de jogos](01-catalogo.webp) | Seis jogos com capas, preços, campo de busca e filtros. |
| 2 | [Histórico de pedidos](02-pedidos-aberto.png) | Pedido #54 em ABERTO, com opções de pagamento demonstrativo e cancelamento. |
| 3 | [Boleto demonstrativo](03-boleto-demo.png) | Documento acadêmico, sem valor bancário, associado ao pedido #54. |
| 4 | [PIX demonstrativo](04-pix-demo.png) | QR Code exclusivamente ilustrativo, não escaneável, e botão de confirmação fictícia. |
| 5 | [Carrinho de compras](05-carrinho.png) | Três jogos, valor estimado de R$ 209,70 e botão de criar pedido. |
| 6 | [Pagamento simulado aprovado](06-pagamento-aprovado.png) | Mensagem de confirmação e pedido #54 alterado visualmente para PAGO. |
| 7 | [Biblioteca digital](07-biblioteca.webp) | Jogos adquiridos exibidos na biblioteca do cliente. |
| 8 | [Área administrativa](08-admin.png) | Formulário e relação de jogos ativos, além da opção de verificação de autorização ADMIN. |

## Sequência observada

O carrinho mostra três jogos e R$ 209,70. O mesmo valor aparece no pedido **#54**, nas visualizações de boleto/PIX, e o histórico posterior exibe o pedido como **PAGO**. A biblioteca mostra os jogos associados à conta do cliente. A área administrativa exibe controles de cadastro e desativação lógica de jogos.

As capturas comprovam **o que foi exibido na interface**, mas não isoladamente o comportamento dos endpoints, as permissões ou a gravação no banco. Para testes complementares, ver [plano de testes](../../plano-testes.md), [matriz de avaliação](../../matriz-avaliacao.md) e [scripts SQL](../../../sql/).

## Galeria de capturas

### Catálogo de jogos

![Catálogo de jogos](01-catalogo.webp)

### Histórico de pedidos

![Histórico de pedidos](02-pedidos-aberto.png)

### Boleto demonstrativo

![Boleto demonstrativo](03-boleto-demo.png)

### PIX demonstrativo

![PIX demonstrativo](04-pix-demo.png)

### Carrinho de compras

![Carrinho de compras](05-carrinho.png)

### Pagamento simulado aprovado

![Pagamento simulado aprovado](06-pagamento-aprovado.png)

### Biblioteca digital

![Biblioteca digital](07-biblioteca.webp)

### Área administrativa

![Área administrativa](08-admin.png)
