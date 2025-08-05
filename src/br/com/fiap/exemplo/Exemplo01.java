package br.com.fiap.exemplo;

import java.util.ArrayList;
import java.util.List;

public class Exemplo01 {
    public static void main(String[] args) {
       //Lista nome de Frutas

        List<String> frutas = new ArrayList();
        frutas.add("Manga");
        frutas.add("Uva");

        frutas.add(0,"Morango");

        frutas.remove(0);


        //Exibir a quantidade de frutas na lista
        System.out.println("Quantidade: " + frutas.size());

        //Exibir o valor da primeira posição da lista
        System.out.println("Valor da primeira posição: " + frutas.get(0));

        for (int i = 0; i < frutas.size(); i++) {
            System.out.println("Posição: " + i + " " + frutas.get(i));

        }


    }
}
