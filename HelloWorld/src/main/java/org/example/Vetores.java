package org.example;

public class Vetores {
    public static void main(String[] args) {
        int[] num = { 1, 2, 3, 4, 5 };
        String[] names = {"Monalisa", "André", "Mayra"};

        int[] numeros = new int[5];
        numeros[0] = 10;
        numeros[1] = 15;
        numeros[2] = 102;
        numeros[3] = 18;
        numeros[4] = 19;



        String[] nomes = new String[3];

        //mostrar
        System.out.println("Vetor de números: " + num);
        System.out.println("Vetor de números: " + numeros);


        //percorrer
        System.out.println("Valores do vetor usando um FOR");
        for (int i = 0; i < num.length; i++) {
            System.out.println("Elementos na posição [" + i + "]" + num[i]);
        }

        //percorrer
        System.out.println("Valores do vetor usando um FOR");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Elementos na posição [" + i + "]" + numeros[i]);
        }


    }
}

