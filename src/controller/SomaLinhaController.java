package controller;

public class SomaLinhaController extends Thread {
    private int[] linha;
    private int indice;

    public SomaLinhaController(int[] linha, int indice) {
        this.linha = linha;
        this.indice = indice;
    }

    public void run() {
        int soma = 0;
        for (int valor : linha) {
            soma += valor;
        }
        System.out.println("Soma da linha " + indice + ": " + soma);
    }
}
