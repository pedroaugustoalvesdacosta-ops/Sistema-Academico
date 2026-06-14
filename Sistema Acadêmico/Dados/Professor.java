package Dados;

import Interfaces.Autenticavel;

public class Professor extends Pessoa implements Autenticavel{

    private String disciplina;
    private String titulaçao;

    public Professor(String nome, String cpf, String disciplina, String titulaçao){
        super(nome, cpf);
        this.disciplina = disciplina;
        this.titulaçao = titulaçao;
    }

    public void getDisciplina(String disciplina){
        this.disciplina = disciplina;
    }

    public String getDisciplina(){
        return disciplina;
    }

    public void getTitulaçao(String titulaçao){
        this.titulaçao = titulaçao;
    }

    public String setTitulaçao(){
        return titulaçao;
    }

    @Override
    public void mostrarDados(){
        System.out.println("-----Professor-----");
        System.out.println("Nome:" + getNome());
        System.out.println("CPF:" + getCPF());
        System.out.println("Disciplina:" + disciplina);
        System.out.println("Titulação:" + titulaçao);
    }

    @Override
    public void login(){
        System.out.println("Professor" + getNome() + "acessou o sistema acadêmico.");
    }

    public void ministrarAula(){
        System.out.println(getNome() + " está ministrando uma aula.");
    }

    
    
}
