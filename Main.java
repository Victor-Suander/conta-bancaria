import static java.lang.IO.*;

void main() {

    ContaBancaria conta = null;
    int opcao;

    do {
        println();
        println("===== MENU DA CONTA BANCARIA =====");
        println("1 - Criar conta (definir titular e limite)");
        println("2 - Depositar");
        println("3 - Sacar");
        println("4 - Consultar saldo + Limite");
        println("0 - Sair");

        String textoOpcao = readln("Escolha uma opcao: ");
        opcao = Integer.parseInt(textoOpcao);

        switch (opcao) {

            case 1:
                String nome = readln("Digite o nome do titular: ");
                String textoLimite = readln("Digite o valor do limite: ");
                double limite = Double.parseDouble(textoLimite);

                conta = new ContaBancaria(nome, limite);

                println("Conta criada para " + conta.getTitular() + " com limite de " + conta.getLimite());
                break;

            case 2:
                if (conta == null) {
                    println("Nenhuma conta criada ainda. Escolha a opcao 1 primeiro.");
                    break;
                }

                String textoDeposito = readln("Digite o valor para depositar: ");
                double valorDeposito = Double.parseDouble(textoDeposito);

                try {
                    conta.depositar(valorDeposito);
                    println("Deposito realizado com sucesso!");
                    println("Saldo atual: " + conta.getSaldo());
                } catch (IllegalArgumentException erro) {
                    println("Nao foi possivel depositar: " + erro.getMessage());
                }
                break;

            case 3:
                if (conta == null) {
                    println("Nenhuma conta criada ainda. Escolha a opcao 1 primeiro.");
                    break;
                }

                String textoSaque = readln("Digite o valor para sacar: ");
                double valorSaque = Double.parseDouble(textoSaque);

                try {
                    conta.sacar(valorSaque);
                    println("Saque realizado com sucesso!");
                    println("Saldo atual: " + conta.getSaldo());
                } catch (IllegalArgumentException erro) {
                    println("Nao foi possivel sacar: " + erro.getMessage());
                }
                break;

            case 4:
                if (conta == null) {
                    println("Nenhuma conta criada ainda. Escolha a opcao 1 primeiro.");
                    break;
                }

                println("Titular: " + conta.getTitular());
                println("Saldo atual: " + conta.getSaldo());
                println("Limite disponivel: " + conta.getLimite());
                break;

            case 0:
                println("Saindo do sistema...");
                break;

            default:
                println("Opcao invalida. Tente novamente.");
                break;
        }

    } while (opcao != 0);
}