package org.example;

public class HashBasico {

    static int indice (String chave, int capacidade){
        int h = chave.hashCode();
        System.out.println(h);
        h = h & 0X7fffffff; // deixar positivo
        return h % capacidade;
    }
    public static void main(String[] args) {

        int capacidade = 5;
        String[] chaves = { "Ana", "Leo", "Maria", "Joao", "Pedro"};

        for(String c : chaves){
            System.out.println(c + " -> indice " + indice(c,capacidade));
        }
    }
}
