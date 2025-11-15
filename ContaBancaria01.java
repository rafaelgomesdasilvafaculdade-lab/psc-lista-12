package ContaBancaria;

public class ContaBancaria01 {

    private String numeroConta;
    private String titular;
    private double saldo;

    // GETTERS
    public String getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // SETTERS COM VALIDAÇÃO
    public void setNumeroConta(String numeroConta) {
        if (numeroConta == null || numeroConta.isEmpty()) {
            System.out.println("Número da conta inválido!");
        } else {
            this.numeroConta = numeroConta;
        }
    }

    public void setTitular(String titular) {
        if (titular == null || titular.isEmpty()) {
            System.out.println("Titular inválido!");
        } else {
            this.titular = titular;
        }
    }
}
