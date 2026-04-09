package br.com.fiap.bean;

public class Funcionario {
    //atributos
    String nome;
    float valorHoraTrabalho;
    //construtores
    public Funcionario() {
    }
    public Funcionario(String nome, float valorHoraTrabalho) {
        this.nome = nome;
        this.valorHoraTrabalho = valorHoraTrabalho;
    }
    //metodos getters e setters
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public float getValorHoraTrabalho() {
        return valorHoraTrabalho;
    }
    public void setValorHoraTrabalho(float valorHoraTrabalho) {
        try {
            if (valorHoraTrabalho <= 0 ) {
                this.valorHoraTrabalho = valorHoraTrabalho;

            } else {
                throw new Exception("Valor incorreto");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    //metodos da classe
    public float calcularSalario(float qtdeHorasTrabalhadaSemana){
        return valorHoraTrabalho * qtdeHorasTrabalhadaSemana ;
    }
}