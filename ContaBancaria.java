public class ContaBancaria {

    private String titular;
    private double saldo;
    private double limite;
    private double limiteUsado;

    public ContaBancaria(String titular, double limite) {
        this.titular = titular;
        this.limite = limite;
        this.saldo = 0.0;
        this.limiteUsado = 0.0;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite - limiteUsado;
    }

    public double getLimiteUsado() {
        return limiteUsado;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do depósito deve ser maior que zero.");
        }

        if (valor <= limiteUsado) {
            limiteUsado = limiteUsado - valor;
        } else {
            double valorRestante = valor - limiteUsado;
            limiteUsado = 0;
            saldo = saldo + valorRestante;
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser maior que zero.");
        }

        double limiteDisponivel = limite - limiteUsado;

        if (valor > saldo + limiteDisponivel) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar o saque.");
        }

        if (valor <= saldo) {
            saldo = saldo - valor;
        } else {
            double valorUsandoLimite = valor - saldo;
            limiteUsado = limiteUsado + valorUsandoLimite;
            saldo = 0;
        }
    }
}