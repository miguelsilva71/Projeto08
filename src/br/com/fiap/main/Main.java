package br.com.fiap.main;

import br.com.fiap.bean.Pessoa;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        pessoa1.setNome("Astrogildo");
        pessoa1.setAnoNascimento(1998);
        int idadePessoa1 = pessoa1.calcularIdade(2026);

        Pessoa pessoa2 = new Pessoa("Berisvaldo", 2003);

        System.out.printf("Pessoa 1\nNome: %s\nIdade: %d anos\n", pessoa1.getNome(), pessoa1.calcularIdade(2026));

        System.out.printf("Pessoa 2\nNome: %s\nIdade: %d anos\n", pessoa2.getNome(), pessoa2.calcularIdade(2026));
    }
}