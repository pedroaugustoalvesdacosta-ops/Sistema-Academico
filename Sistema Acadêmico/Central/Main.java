package Central;
import Dados.*;




public class Main{
    
    public static void main(String[] args){

        Aluno aluno = new Aluno("Pedro", "07158791124", "Eng.Computação", 5);

        Professor professor = new Professor("Guilherme", "03459414224", "Técnicas de Programação", "Mestre");

        Secretaria secretaria = new Secretaria();

        aluno.login();
        professor.login();

        System.out.println();

        aluno.mostrarDados();
        System.out.println();

        professor.mostrarDados();
        System.out.println();

        aluno.estudar();
        professor.ministrarAula();

        System.out.println();

        secretaria.cadastrarPessoa(aluno);
        secretaria.cadastrarPessoa(professor);

        System.out.println("-----Lista de pessoas-----");
        secretaria.listarPessoas();
        
    }
}
