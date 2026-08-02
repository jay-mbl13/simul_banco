/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Estudante
 */
public class ContaPoupaca extends ContaBancaria {
    private int meses_de_aplic,taxa_rendimento,valor_aplicado;
    
    private void aplicar(){
        System.out.println("Aplicar");
    }
    
    private void posicao(int meses){
        //(valor aplicado * numero do mês) * ((valor aplicado * numero do mês) * taxa de rendimento).
        System.out.println("sei la");
    }
    
    @Override    
    protected void ler_dados(){       
        super.ler_dados();
        System.out.println("Obrigado por poupar connosco...");
    }
}
