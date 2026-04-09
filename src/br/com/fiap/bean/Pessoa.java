package br.com.fiap.bean;

import java.time.LocalDate;

public class Pessoa {
    //atributos
    private String nome;
    private int anoNascimento;
    //construtores (Alt+Insert)
    public Pessoa() {
    }
    public Pessoa(String nome, int anoNascimento) {
        this.nome = nome;
        //this.anoNascimento = anoNascimento;
        setAnoNascimento(anoNascimento);
    }
    //metodos getters e setters
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getAnoNascimento() {
        return anoNascimento;
    }
    public void setAnoNascimento(int anoNascimento) {
        try {
            LocalDate dataAtual = LocalDate.now();
            if (anoNascimento >= 1900 && anoNascimento <= dataAtual.getYear()) {
                this.anoNascimento = anoNascimento;
            } else {
                throw new Exception("Valor inválido(min=1900 até max=ano atual");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    //metodos da classe
    public int calcularIdade(int anoAtual){
        return anoAtual - anoNascimento;
    }

}