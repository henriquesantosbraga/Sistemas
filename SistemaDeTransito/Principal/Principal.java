package Principal;

import javax.swing.JOptionPane;
import ClasseMetodos.Construtor;
import java.util.Random;
import java.io.*;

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
                    + "| 5- Gravar na memoria     | \n"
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
                    break;
                case 4:
                    PACIMA();
                    break;
                case 5:
                    gravarNaMemoria();
            }
        }
    }
    public static Construtor[] Cadastro(Construtor[] Estatistica) throws IllegalArgumentException{
        Random random = new Random();
        for(int i = 0; i < Estatistica.length; i++) {
            Estatistica[i] = new Construtor();
            Estatistica[i].CodigoCidade = random.nextInt(100);
            Estatistica[i].NomeCidade = JOptionPane.showInputDialog(null, "qual o nome da cidade?");
            Estatistica[i].QTDAcidentes = random.nextInt(1000);
        }
        return Estatistica;
    }
    
    public static void PQTDAcidentes() throws IllegalArgumentException{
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
    public static void PMAIORMENOR() throws IllegalArgumentException{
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
    
    public static void PACIMA() {
        int soma = 0;
        int contador = 0;
        
        for(int i = 0; i < Estatistica.length; i++) {
            if(Estatistica[i] != null) {
                soma += Estatistica[i].QTDAcidentes;
                contador++;
            }
        }
        
        if(contador == 0) {
            System.out.println("nenhum dado cadastrado");
            contador++;
        }
        
        double media = (double) soma / contador;
        System.out.println("Média de acidentes: " + media);
        
        for (int i = 0; i < Estatistica.length; i++) {
            if (Estatistica[i] != null) {
                if (Estatistica[i].QTDAcidentes > media) {

                    System.out.println("Código: " + Estatistica[i].CodigoCidade);
                    System.out.println("Cidade: " + Estatistica[i].NomeCidade);
                    System.out.println("Acidentes: " + Estatistica[i].QTDAcidentes);
                }
            }
        }
    }
    public static void gravarNaMemoria() throws IllegalArgumentException {
        try {
        FileWriter arquivo = new FileWriter("cidades.txt");
        PrintWriter gravar = new PrintWriter(arquivo);

        for (int i = 0; i < Estatistica.length; i++) {
            if (Estatistica[i] != null) {

                gravar.println(Estatistica[i].CodigoCidade + ";" +
                               Estatistica[i].NomeCidade + ";" +
                               Estatistica[i].QTDAcidentes);
            }
        }

        gravar.close();
        System.out.println("Dados gravados com sucesso!");

    } catch (IOException e) {
        System.out.println("Erro ao gravar arquivo: " + e.getMessage());
    }
    }
}
