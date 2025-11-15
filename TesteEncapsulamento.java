package ContaBancaria;

public class TesteEncapsulamento {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria();

        
        conta.setNumeroConta("77777-1");
        conta.setTitular("Carlos Eduardo");

        
        conta.depositar(1000);  
        conta.depositar(-10);    

        conta.sacar(200);        
        conta.sacar(5000);      
        conta.sacar(-5);         

       
        System.out.println("\nSaldo final: R$ " + conta.getSaldo());
    }
}
