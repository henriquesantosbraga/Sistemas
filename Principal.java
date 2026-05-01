package Principal;

import javax.swing.JOptionPane;
import ClasseMetodos.Construtor;
import java.util.Random;

public class Principal {
    public static Construtor[] Estatistica = new Construtor[10];
    public static void main(String[] args) {
        int menu = 0;
        
        while(menu != 9) {
            JOptionPane.showMessageDialog(null, "-------------------- \n"
                    + "|   MENUS ESTATISTICA     | \n"
                    + "| 1- Cadastro Estatistica     | \n"
                    + "| 2- Consulta por qtd acidentes     | \n"
                    + "| 3- Consulta pora estatistica de acidentes     | \n"
                    + "| 4 Acidentes acima da media das 10 cidades     | |n"
                    + "-------------------- ");
            menu = Integer.parseInt(JOptionPane.showInputDialog(""));
            switch(menu) {
                case 1:
                    Estatistica = Cadastro(Estatistica);
                    break;
                case 2:
                    PQTDAcidentes();
                    break;
                case 3:
                    PMAIORMENOR();
            }
        }
    }
    public static Construtor[] Cadastro(Construtor[] Estatistica) {
        Random random = new Random();
        for(int i = 0; i < Estatistica.length; i++) {
            Estatistica[i] = new Construtor();
            Estatistica[i].CodigoCidade = random.nextInt(1000);
            Estatistica[i].NomeCidade = random.next;
            Estatistica[i].QTDAcidentes = Integer.parseInt(JOptionPane.showInputDialog("Qual a quantidade de acidentes?"));
        }
        return Estatistica;
    }
    
    public static void PQTDAcidentes() {
      for(int i = 0; i < Estatistica.length; i++) {
        if(Estatistica[i] != null) {
            if(Estatistica[i].QTDAcidentes > 100 && Estatistica[i].QTDAcidentes < 500) {

                System.out.println("Código: " + Estatistica[i].CodigoCidade);
                System.out.println("Cidade: " + Estatistica[i].NomeCidade);
                System.out.println("Acidentes: " + Estatistica[i].QTDAcidentes);
            }
        }
    }
  }
    public static void PMAIORMENOR() {
        if(Estatistica[0] == null) {
            System.out.println("nehum dado cadastrado");
            return;
        }
        
        Construtor maior = Estatistica[0];
        Construtor menor = Estatistica[0];
        
        for(int i = 0; i < Estatistica.length; i ++) {
            if(Estatistica[i] != null) {
                if(Estatistica[i].QTDAcidentes > maior.QTDAcidentes) {
                    maior = Estatistica[i];
                }
                if(Estatistica[i].QTDAcidentes < menor.QTDAcidentes) {
                    menor = Estatistica[i];
                }
            }
        }
  }
}
