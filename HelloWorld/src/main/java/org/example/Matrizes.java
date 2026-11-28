package org.example;

public class Matrizes {
    public static void main(String[] args) {
        // Declaração de variáveis primitivas
        int numero = 5;
        double preco = 36.89;
        boolean aprovado = false;
        int quantidadeAlunos = 10;

        // Estrutura de controle de fluxo (if-else)
        if (numero >= 7) {
            System.out.println("O aluno está aprovado. Nota: "  + numero);
        } else {
            System.out.println("O aluno tirou menos que 7. Está reprovado.");
        }

        // Estrutura de repetição (for loop)
        for (int i = 0; i < quantidadeAlunos; i++) {
            System.out.println("Esse é o aluno númedo: " + i);
        }
        // Tratamento de exceção
        try {
            Object texto = "Isso é uma String";
            Integer num = (Integer) texto;
        } catch (ArithmeticException e) {
            System.out.println("Erro: Uma variável do tipo string, não pode ser convertida para número.");
        }

        // Manipulação de array (vetor)
        int[] valores = {11, 22, 33, 44, 55};
        for (int v : valores) {
            System.out.println("Valor do array: " + v);
        }
        // Exemplo de matriz (array bidimensional)
        int[][] matrix = {
                {13, 22, 33},
                {45, 53, 62},
                {75, 84, 94}
                };
        // Imprimindo a matriz
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
