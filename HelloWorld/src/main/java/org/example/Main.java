package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, world! :)");
        //tipos de dados primitivos não são recomendados para serem usados no mercado, por só permitir uma quantidade
        //pequena de dados


        //8 bits, intervalo de -128 a 127
        byte oitoBits = 100;

        //16 bits, intervalo de -32,768 a 32,767
        short numeroMuitoPequeno = 32;

        //32 bits
        int inteiro = 32000;

        //64 bits
        long numeroMuitoGrande = 164000;

        //32 bits
        float decimalSimples = 31;

        //64 bits
        double decimalPreciso = 34.5;

        //16 bits, caracter Unicode
        char caractere = 'a';

        //true ou false
        boolean teste = true;

        System.out.println(oitoBits);
        System.out.println(numeroMuitoPequeno);
        System.out.println(inteiro);
        System.out.println(numeroMuitoGrande);
        System.out.println(decimalSimples);
        System.out.println(decimalPreciso);
        System.out.println(caractere);
        System.out.println(teste);

    }
}