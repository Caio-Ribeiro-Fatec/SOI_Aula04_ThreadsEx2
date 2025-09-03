package view;

import controller.SomaLinhaController;

public class Main {
    public static void main(String[] args) {
        int linhas = 3;
        int colunas = 5;
        int[][] matriz = new int[linhas][colunas];

        System.out.println("Matriz gerada:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                matriz[i][j] = (int) (Math.random() * 100) + 1;
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nResultados das somas:");

        for (int i = 0; i < linhas; i++) {
            SomaLinhaController t = new SomaLinhaController(matriz[i], i);
            t.start();
        }
    }
}
