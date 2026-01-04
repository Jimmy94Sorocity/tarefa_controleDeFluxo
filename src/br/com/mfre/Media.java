package br.com.mfre;

import java.util.Scanner;

/**
 * @author matheus.fre
 */
public class Media {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int somaDasNotas = 0;

        for (int i = 1; i <=4; i++ ){
            System.out.println("Digite a nota da " + (i) + " " + "prova: ");
            somaDasNotas += s.nextInt();

        }


        String resultadoFinal = getResult(somaDasNotas);
        System.out.println(resultadoFinal);
    }

    public static String getResult(int somaDasNotas) {
        double media = somaDasNotas / 4;
        if (media >= 7) {
            System.out.println("Você está aprovado !!!!!!");
        } else if (media < 7 && media >= 5) {
            System.out.println("Você está em recuperação");
        } else {
            System.out.println("Você está reprovado :( ");
        }
        return "";
    }
}
