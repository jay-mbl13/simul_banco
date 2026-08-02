
import java.util.Random;
import java.util.Scanner;

public class ContaBancaria {
    Scanner s = new Scanner(System.in);
    Random r = new Random();
    protected String cliente;
    protected int numero_da_conta, tipo_de_conta;
    protected float saldo;
    
    
    private void abrir(){   
        System.out.println("Dados do cliente");
        System.out.print("nome: ");
        s.nextLine();
        cliente = s.nextLine();
        System.out.print("Numero da conta: ");
        numero_da_conta = r.nextInt(10,1000);
        System.out.print(" " + numero_da_conta +"\n");
        System.out.print("Conta poupanca? sim, \'1\' ou nao, \'0\': ");
        tipo_de_conta = s.nextInt();// 2 tipos: normal e poupança
        System.out.print("valor inicial: ");
        saldo = s.nextFloat();           
    }
    
    private void consultar(){
        System.out.print("Você tem actualmente: " + saldo);
    }
    
    protected void dados(){
        System.out.println("\n\n-----Dados da conta-----");
        System.out.println("nome de cliente: " + cliente);
        System.out.println("numero da conta: " + numero_da_conta);
        System.out.println("tipo de conta: " + tipo_de_conta);
        System.out.printf("saldo actual: %3.2f", saldo);
        
    }
    
    protected void depositar(){
        float valor_deposito;
        System.out.print("Diga o valor a depositar: ");
        valor_deposito = s.nextFloat();
        saldo = saldo + valor_deposito;
        System.out.printf("Você tem actualmente: %3.2f", saldo);
    }
    
    protected void levantar(){
            float valor_a_levantar;
            System.out.print("Diga o valor a levantar: ");
            valor_a_levantar = s.nextFloat();
            if(valor_a_levantar < saldo){
                saldo = saldo - valor_a_levantar;
                System.out.printf("Você tem actualmente: %3.2f", saldo);
            } else{
                System.out.println("Não tem fundos suficientes...");
            }
    }
    
    protected char menu(){
            System.out.println("\n\n-----Menu-----");
            System.out.println("1 - abrir");
            System.out.println("2 - Dados da conta");
            System.out.println("3 - Consultar");
            System.out.println("4 - Levantar");
            System.out.println("5 - Depositar");
            System.out.println("0 - voltar");

            return s.next().charAt(0);
        }
    
    protected void ler_dados(){
        boolean rep = true;
        while(rep){
        char opc = menu();
        
        switch(opc){
            case '1': abrir();
                    break;
                case '2': dados();
                    break;
                case '3': consultar();
                    break;
                case '4': levantar();
                    break;
                case '5': depositar();
                    break;
                case '0':
                    rep = false;
                    break;
                default: System.out.println("entrada incorrecta");
                    System.out.println(opc);
                    break;
            }
        }
    }
}
