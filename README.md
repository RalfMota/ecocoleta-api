# EcoColeta API

Back-end em Java do [EcoColeta Solidária](https://github.com/RalfMota/ecocoleta), plataforma de coleta seletiva e inclusão socioambiental em Campo Grande - MS. O front-end já tem uma [demonstração online](https://ralfmota.github.io/ecocoleta/).

> **Estado atual:** projeto em construção, na fase de Java puro. As regras de negócio estão sendo escritas e testadas antes da entrada do Spring Boot. **Ainda não há API HTTP nem banco de dados.**

## Por que este projeto importa

O Brasil reciclou 8,3% dos resíduos sólidos urbanos em 2023 ([Panorama dos Resíduos Sólidos 2024, Abrema](https://www.metropoles.com/brasil/economia-br/reciclagem-no-brasil-ainda-e-baixa-mas-fatores-podem-reverter-cenario)), e quase 90% do material reciclável do país é coletado por catadores ([Ipea, citado pelo O Povo](https://www.opovo.com.br/noticias/brasil/2025/01/16/como-o-brasil-poderia-melhorar-a-destinacao-do-seu-lixo.html)).

A EcoColeta organiza o encontro entre quem separa o material em casa e quem vive dele.

## O papel desta API

Hoje o front-end guarda os dados no navegador de cada pessoa (`localStorage`). Por isso, o pedido criado por um morador não chega ao aparelho do catador. A API passa a ser a fonte única dos dados e o lugar onde as regras são garantidas.

```text
Front-end (Vue 3)  →  API (Java + Spring Boot)  →  PostgreSQL
                            └→  ViaCEP
```

## Funcionalidades planejadas

| Quem | O que pode fazer |
|---|---|
| **Morador** | Criar conta, agendar uma coleta, acompanhar e cancelar o pedido |
| **Catador** | Ver pedidos abertos, aceitar, desistir e registrar o peso real |
| **Visitante** | Ver o painel de impacto e a lista de materiais, sem login |

Materiais: papel e papelão, plástico, vidro, metal e misto.

Regras principais:

- o endereço completo só aparece para o morador dono do pedido e para o catador que aceitou;
- se dois catadores aceitarem o mesmo pedido ao mesmo tempo, só o primeiro consegue;
- o painel soma o peso real das coletas concluídas, sem expor nome nem endereço;
- um peso mais de 3 vezes o estimado, ou menor que um terço dele, exige confirmação.

## O que já funciona

- Conferência de peso: diz se o peso real está fora do esperado em relação ao estimado.
- Leitura do peso digitado com vírgula ou ponto, com mensagem clara para entrada inválida.
- Programa de console que usa as duas peças acima.

## Tecnologias

| Em uso | Planejadas |
|---|---|
| Java 21 | Spring Boot (Web, Data JPA, Validation, Actuator) |
| Maven, com wrapper | PostgreSQL 16 e Flyway |
| JUnit 5 e AssertJ | Spring Security com JWT |
| | Integração com a ViaCEP |
| | OpenAPI (Swagger UI) |
| | Docker, GitHub Actions e AWS |

## Testes

Hoje há **testes unitários** (JUnit 5 e AssertJ) da conferência de peso e da leitura do peso, incluindo:

- **valores-limite:** exatamente 3 vezes e exatamente um terço do estimado, e um estimado que não é divisível por três;
- **entradas inválidas:** peso nulo, zero ou negativo, texto vazio e texto que não é número.

Nas próximas etapas:

| Tipo | Ferramenta | O que vai cobrir |
|---|---|---|
| Unitário de serviço | Mockito | Orquestração, permissões de dono e falha da ViaCEP |
| Web | MockMvc | Status HTTP, validação e permissões por perfil |
| Integração | Testcontainers com PostgreSQL | Migrações, restrições do banco e aceite concorrente |

## Como executar

Pré-requisito: JDK 21. No Windows, troque `./mvnw` por `.\mvnw.cmd`.

```bash
./mvnw verify
java -cp target/classes br.com.ecocoleta.agendamento.ConferenciaDePesoConsole
```

## Decisões técnicas

- **Pesos em `BigDecimal`**, porque `double` erra em decimais.
- **Multiplicar em vez de dividir por 3** na conferência de peso: a divisão não é exata, e o arredondamento mudaria o resultado no limite.
- **Pacotes por funcionalidade** (`agendamento`, `comum`), e não por tipo técnico.
- **Regras fora do console**, para a API reaproveitar o mesmo código testado.

## Roteiro

1. **Java puro (atual):** núcleo do domínio com testes.
2. Spring Boot, banco, agendamentos, fluxo do catador e painel.
3. Testes de integração, segurança e consulta de CEP.
4. Documentação, Docker, integração com o front-end e deploy na AWS.
