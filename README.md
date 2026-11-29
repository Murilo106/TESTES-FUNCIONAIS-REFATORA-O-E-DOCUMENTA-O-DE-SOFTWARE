Projeto Calculadora - Testes Funcionais, Refatoração e Documentação

Repositório desenvolvido para a atividade acadêmica da Facens, focado na aplicação de testes funcionais, boas práticas de refatoração de código e documentação de software em Java.

 Estrutura do Projeto

O código-fonte e a classe de testes encontram-se organizados dentro do pacote padrão do projeto:```text
projeto_calculadora/
│
└── src/
    └── calculadora/
        ├── Calculadora.java
        └── TesteCalculadora.java
🛠️ Tecnologias Utilizadas
  Linguagem: Java
  Controle de Versão: Git e GitHub
  Ambiente de Desenvolvimento: Visual Studio Code (VS Code)
🧪 Evidências dos Testes Funcionais
A classe TesteCalculadora.java valida as quatro operações matemáticas básicas (+, -, *, /), além de cobrir cenários de erro como a divisão por zero e operações inválidas.
📌 Cenários Validados:
1. Adição: $2 + 3 = 5$
2. Subtração: $10 - 4 = 6$
3. Multiplicação: $3 \times 5 = 15$
4. Divisão: $8 \div 2 = 4$
5. Tratamento de Erro (Divisão por zero): $8 \div 0$ (Retorna aviso no console e resultado 0)
6. Tratamento de Operação Inválida: Símbolo desconhecido (Retorna aviso no console e resultado 0)
