package test;

import dominio.ContaBancaria;

public class ContaBancariaTest01 {
    public static void main(String[] args) {
        ContaBancaria conta01 = new ContaBancaria();
        conta01.setTitular("Rafael");
        conta01.setNumeroConta(1001);

        ContaBancaria conta02 = new ContaBancaria();
        conta02.setTitular("Ana");
        conta02.setNumeroConta(1002);

        conta01.depositar(1000);
        conta01.sacar(350);
        conta02.depositar(500);

        System.out.println("---- Após as operações válidas ----");
        System.out.println("========== CONTA 01 ==========");
        conta01.exibirDados();
        System.out.println("========== CONTA 02 ==========");
        conta02.exibirDados();

        System.out.println();
        System.out.println("---- Testando as validações ----");
        conta01.depositar(-100);
        conta01.sacar(5000);
        conta02.depositar(0);
        conta02.sacar(-50);
        conta01.setTitular("");
        conta02.setNumeroConta(-1);
        System.out.println("========== CONTA 01 ==========");
        conta01.exibirDados();
        System.out.println("========== CONTA 02 ==========");
        conta02.exibirDados();

        // conta01.saldo = 999999;
        // Essa linha não compila: "saldo has private access in dominio.ContaBancaria".
        // Se o saldo pudesse ser alterado direto, qualquer parte do programa poderia
        // criar dinheiro sem depósito. Por isso ele é private e não tem setter público.

        System.out.println();
        System.out.println("---- Desafio extra: transferência ----");
        conta01.transferir(conta02, 150);
        conta01.transferir(null, 10);
        conta01.transferir(conta02, 99999);
        System.out.println("========== CONTA 01 ==========");
        conta01.exibirDados();
        System.out.println("========== CONTA 02 ==========");
        conta02.exibirDados();
    }
}
