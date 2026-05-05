import javax.print.attribute.standard.Media;

public class Aluno {
    String nome;
    double nota1;
    double nota2;

    public double calcularMedia(){
        return( nota1 + nota2);

    }
    public void verificarSituacao(){
        System.out.println("Aluno:" + nome);
        System.out.println("Media final: " + Media);
        if (Media>=6.0){
            System.out.println("APROVADO!");
            System.out.println("REPROVADO!");
        }
    }
}
