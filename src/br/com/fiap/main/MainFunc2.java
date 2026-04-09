package br.com.fiap.main;

import br.com.fiap.bean.Funcionario;

import java.time.LocalDate;
import java.util.Scanner;

public class MainFunc2 {
    public static void main(String[] args) {
        Funcionario funcionario1;
        Scanner scan;
        try {
            scan = new Scanner(System.in);
            System.out.println("Digite o nome e o valor da hora de trabalho");
            funcionario1 = new Funcionario(scan.nextLine(), scan.nextFloat());
            System.out.printf("Funcionario 1 \nNome %s\n Valor da hora do trabalho %.2f R$\n", funcionario1.getNome(), funcionario1.getValorHoraTrabalho());
            LocalDate hoje =  LocalDate.now();
            System.out.printf("Data: %d/%d/%d\n",hoje.getDayOfMonth(), hoje.getMonthValue(),hoje.getYear());

        } catch (Exception e) {
            System.out.println("Errado");
        }
    }
}
