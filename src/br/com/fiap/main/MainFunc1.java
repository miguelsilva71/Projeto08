package br.com.fiap.main;

import br.com.fiap.bean.Funcionario;

import java.time.LocalDate;

public class MainFunc1 {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario();
        funcionario1.setNome("Miguel");
        funcionario1.setValorHoraTrabalho(1000);
       float salario = funcionario1.calcularSalario(50);

        Funcionario funcionario2 = new Funcionario("Ademir", 1000);
        funcionario2.calcularSalario(500);

        System.out.printf("Funcionario 1 \nNome %s\n Valor da hora do trabalho %.2f R$\n", funcionario1.getNome(), funcionario1.getValorHoraTrabalho());

        System.out.printf("Funcionario 2\nNome %s\n Valor da hora do trabalho %.2f R$\n", funcionario2.getNome(), funcionario2.getValorHoraTrabalho());
        LocalDate hoje = LocalDate.now();

        System.out.printf("Data: %d/%d/%d\n",hoje.getDayOfMonth(), hoje.getMonthValue(),hoje.getYear());

    }
}
