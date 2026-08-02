
import java.util.HashMap;
import java.util.Scanner;

public class Contas {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ContaBancaria a1 = new ContaBancaria();
        ContaPoupaca a2 = new ContaPoupaca();
        HashMap<String,ContaBancaria> lista = new HashMap<String,ContaBancaria>();
        lista.put("Jay",a1);
        
        boolean rep = true;
        int opc;
        while (rep){
            System.out.println("\n\n-----Menu-----");
            System.out.println("1 - Conta normal");
            System.out.println("2 - Conta de poupanca");
            System.out.println("0 - Encerrar");

            opc = s.nextInt();
            switch(opc){
                case 1: a1.ler_dados();
                    break;
                case 2: a2.ler_dados();
                    break;
                case 0: ;
                    rep = false;
                    break;
                default: System.out.println("entrada incorrecta");
            }
        }
    }
    
}