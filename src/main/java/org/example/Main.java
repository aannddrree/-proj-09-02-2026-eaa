package org.example;

import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Vou utilizar a classe HashMap
        Map<String, Integer> notas = new HashMap<>();

        notas.put("Ana", 8);
        notas.put("Joao", 6);
        notas.put("Maria", 10);

        // Vamos fazer um busca utilizando o get
        System.out.println("Nota de Maria: " + notas.get("Maria"));

        // vou verificar se uma informação existe
        System.out.println("Tem Ana? " + (notas.containsKey("Ana") ? "Sim":"Não"));

        //atualizar o joao
        notas.put("Joao", 9);
        System.out.println("Nota do João (atualizada): " + notas.get("Joao"));

        //remover um item da minha tabela hash
        notas.remove("Ana");
        System.out.println("Tem Ana agora? " + (notas.containsKey("Ana")? "Sim": "Já era...rs"));

        // Mostrar tudo
        System.out.println("Tudo: "+ notas);
    }
}