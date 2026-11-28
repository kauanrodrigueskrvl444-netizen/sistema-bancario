# Mini Projeto 02: Sistema Bancário

Conta bancária com encapsulamento e regras de negócio: depósito, saque e transferência validados.

**Aluno:** Kauã Rodrigues Zeferino

## Como executar

**IntelliJ IDEA:** File > Open e escolha a pasta do projeto (já vem configurado). Se aparecer "Setup SDK", escolha o JDK 21. Depois abra `src/test/ContaBancariaTest01.java` e clique no play verde ao lado do `main`.

Terminal:

```
javac -encoding UTF-8 -d out src/dominio/ContaBancaria.java src/test/ContaBancariaTest01.java
java -cp out test.ContaBancariaTest01
```

## Regras implementadas

- `titular`, `numeroConta` e `saldo` são `private`.
- O titular não pode ser `null`, vazio ou só espaços. O número da conta precisa ser maior que zero.
- **Não existe `setSaldo()`**: o saldo só muda por `depositar()`, `sacar()` e `transferir()`.
- Depósito e saque precisam ser maiores que zero e não podem ser NaN ou infinito.
- O saque não pode passar do saldo.
- Operação inválida mostra uma mensagem e o saldo não muda.
- Desafio extra: `transferir(destino, valor)` recusa destino `null`, a própria conta, valor inválido e saldo insuficiente.

## Saída do programa

```
---- Após as operações válidas ----
========== CONTA 01 ==========
Titular: Rafael
Número da conta: 1001
Saldo: R$ 650,00
========== CONTA 02 ==========
Titular: Ana
Número da conta: 1002
Saldo: R$ 500,00

---- Testando as validações ----
Depósito recusado na conta 1001: valor inválido (-100.0).
Saque recusado na conta 1001: saldo insuficiente.
Depósito recusado na conta 1002: valor inválido (0.0).
Saque recusado na conta 1002: valor inválido (-50.0).
Erro: o titular não pode ficar vazio.
Erro: o número da conta precisa ser maior que zero.
(saldos continuam R$ 650,00 e R$ 500,00)

---- Desafio extra: transferência ----
Transferência recusada: conta de destino inexistente.
Transferência recusada: saldo insuficiente.
Rafael: R$ 500,00
Ana: R$ 650,00
```

## E o `conta01.saldo = 999999;`?

O código não compila: `saldo has private access in dominio.ContaBancaria`. O saldo é `private` e não tem setter
público de propósito. Se tivesse, qualquer parte do programa poderia criar dinheiro sem passar por um depósito.
Assim, toda mudança no saldo passa por um método que confere a regra de negócio.
