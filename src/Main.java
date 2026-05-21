class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

class FaltaDeCedulasException extends Exception {
    public FaltaDeCedulasException(String mensagem) {
        super(mensagem);
    }
}

public class Main {

    public static void realizarSaque(double saldo, double valorSaque, int notasDe10) throws SaldoInsuficienteException {

        if (saldo < valorSaque) {
            throw new SaldoInsuficienteException("Erro:Seu saldo esta insuficiente.");
        }

        saldo -= valorSaque;

        try {

            int quantidadeNotas = (int) valorSaque / 10;

            if (notasDe10 < quantidadeNotas) {
                throw new FaltaDeCedulasException("Erro: Sem cédulas.");
            }

            notasDe10 -= quantidadeNotas;

            System.out.println("Seu saque foi realizado com sucesso!");
            System.out.println("O valor que foi sacado: R$ " + valorSaque);
            System.out.println("O saldo restante e: R$ " + saldo);

        } catch (FaltaDeCedulasException e) {

            saldo += valorSaque;

            System.out.println(e.getMessage());
            System.out.println("A operação foi cancelada.");
            System.out.println("Seu saldo foi devolvido: R$ " + saldo);
        }
    }

    public static void main(String[] args) {

        double saldo = 100;
        double valorSaque = 50;
        int notasDe10 = 2;

        try {

            realizarSaque(saldo, valorSaque, notasDe10);

        } catch (SaldoInsuficienteException e) {

            System.out.println(e.getMessage());
        }
    }
}