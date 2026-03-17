package org.example;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("*** CONSTRUTOR DE ÁRVORE B+ ***");
        System.out.println();

        // Solicitar números da raiz
        System.out.println("Digite os 2 valores para a RAIZ (separados por espaço):");
        int[] raiz = new int[2];
        raiz[0] = scanner.nextInt();
        raiz[1] = scanner.nextInt();

        // Solicitar números da folha esquerda
        System.out.println("Digite os 3 valores para a FOLHA ESQUERDA (separados por espaço):");
        int[] folhaEsquerda = new int[3];
        folhaEsquerda[0] = scanner.nextInt();
        folhaEsquerda[1] = scanner.nextInt();
        folhaEsquerda[2] = scanner.nextInt();

        // Solicitar números da folha do meio
        System.out.println("Digite os 3 valores para a FOLHA DO MEIO (separados por espaço):");
        int[] folhaMeio = new int[3];
        folhaMeio[0] = scanner.nextInt();
        folhaMeio[1] = scanner.nextInt();
        folhaMeio[2] = scanner.nextInt();

        // Solicitar números da folha direita
        System.out.println("Digite os 3 valores para a FOLHA DIREITA (separados por espaço):");
        int[] folhaDireita = new int[3];
        folhaDireita[0] = scanner.nextInt();
        folhaDireita[1] = scanner.nextInt();
        folhaDireita[2] = scanner.nextInt();

        // Ordenar os arrays para manter a propriedade da árvore B+
        Arrays.sort(raiz);
        Arrays.sort(folhaEsquerda);
        Arrays.sort(folhaMeio);
        Arrays.sort(folhaDireita);

        System.out.println();
        System.out.println("Árvore B+ construída com sucesso!");
        System.out.println("Raiz: " + Arrays.toString(raiz));
        System.out.println("Folha Esquerda: " + Arrays.toString(folhaEsquerda));
        System.out.println("Folha do Meio: " + Arrays.toString(folhaMeio));
        System.out.println("Folha Direita: " + Arrays.toString(folhaDireita));
        System.out.println();

        // Perguntar qual valor deseja buscar
        System.out.print("Digite o valor que deseja buscar na árvore: ");
        int valorBuscado = scanner.nextInt();

        // Realizar a busca
        buscar(raiz, folhaEsquerda, folhaMeio, folhaDireita, valorBuscado);

        scanner.close();
    }

    private static void buscar(int[] raiz, int[] folhaEsquerda, int[] folhaMeio, int[] folhaDireita, int valorBuscado) {
        System.out.println("\n*** Buscando na árvore B+ ***");
        System.out.println("Valor procurado: " + valorBuscado);
        System.out.println();

        System.out.println("1. Olhando a raiz: [" + raiz[0] + " | " + raiz[1] + "]");

        int[] folhaEscolhida;

        if (valorBuscado < raiz[0]) {
            System.out.println("2. Como " + valorBuscado + " < " + raiz[0] + ", vamos para folha esquerda");
            folhaEscolhida = folhaEsquerda;
            System.out.println("3. Descendo para folha: " + Arrays.toString(folhaEsquerda));

        } else if (valorBuscado >= raiz[0] && valorBuscado < raiz[1]) {
            System.out.println("2. Como " + raiz[0] + " <= " + valorBuscado + " < " + raiz[1] + ", vamos para a folha do meio");
            folhaEscolhida = folhaMeio;
            System.out.println("3. Descendo para a folha: " + Arrays.toString(folhaMeio));

        } else {
            System.out.println("2. Como " + valorBuscado + " >= " + raiz[1] + ", vamos para folha da direita");
            folhaEscolhida = folhaDireita;
            System.out.println("3. Descendo para folha: " + Arrays.toString(folhaDireita));
        }

        System.out.println();

        boolean encontrou = false;

        for (int i = 0; i < folhaEscolhida.length; i++) {
            System.out.println("4. Verificando valor: " + folhaEscolhida[i]);

            if (folhaEscolhida[i] == valorBuscado) {
                encontrou = true;
                System.out.println("5. ✅ Valor encontrado na posição " + i + " da folha!");
                break;
            }
        }

        if (!encontrou) {
            System.out.println("5. ❌ Valor não encontrado na folha");
        }
    }
}