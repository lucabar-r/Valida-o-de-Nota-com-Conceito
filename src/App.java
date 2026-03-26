// Nome: Luca Barbosa Rodrigues
// Matrícula: 1252211620889

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

       
        System.out.print("Digite a nota (0 a 100): ");
        double nota = leitor.nextDouble();

        
        while (nota < 0 || nota > 100) {
            System.out.println("Nota inválida. Tente novamente.");
            System.out.print("Digite a nota (0 a 100): ");
            nota = leitor.nextDouble( );
        }

       
        if (nota >= 90) {
            System.out.println("Conceito: A");
        } else if (nota >= 75) {
            System.out.println("Conceito: B");
        } else if (nota >= 60) {
            System.out.println("Conceito: C");
        } else {
            System.out.println("Conceito: D (Reprovado)");
        }

        leitor.close();
    }
}