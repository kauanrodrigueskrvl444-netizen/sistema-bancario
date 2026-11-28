package dominio;

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            System.out.println("Erro: o titular não pode ficar vazio.");
            return;
        }
        this.titular = titular;
    }

    public void setNumeroConta(int numeroConta) {
        if (numeroConta <= 0) {
            System.out.println("Erro: o número da conta precisa ser maior que zero.");
            return;
        }
        this.numeroConta = numeroConta;
    }

    // Não existe setSaldo(): o saldo só muda por depositar(), sacar() e transferir().

    public String getTitular() {
        return titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    private boolean valorValido(double valor) {
        return valor > 0 && !Double.isNaN(valor) && !Double.isInfinite(valor);
    }

    public void depositar(double valor) {
        if (!valorValido(valor)) {
            System.out.println("Depósito recusado na conta " + numeroConta + ": valor inválido (" + valor + ").");
            return;
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (!valorValido(valor)) {
            System.out.println("Saque recusado na conta " + numeroConta + ": valor inválido (" + valor + ").");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saque recusado na conta " + numeroConta + ": saldo insuficiente.");
            return;
        }
        this.saldo -= valor;
    }

    // Desafio extra
    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            System.out.println("Transferência recusada: conta de destino inexistente.");
            return;
        }
        if (destino == this) {
            System.out.println("Transferência recusada: a conta de destino é a mesma de origem.");
            return;
        }
        if (!valorValido(valor)) {
            System.out.println("Transferência recusada: valor inválido (" + valor + ").");
            return;
        }
        if (valor > saldo) {
            System.out.println("Transferência recusada: saldo insuficiente.");
            return;
        }
        this.saldo -= valor;
        destino.saldo += valor;
    }

    public void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.printf("Saldo: R$ %,.2f%n", this.saldo);
    }
}
