public class Pessoa {
    // Atributos
    String nome;
    int idade;

    // aumentar a idade.
    public void fazeraniversario(){ idade = idade+1;
        //
    }
    // Dados da pessoa.
    public void apresentar(){
        System.out.println(" Nome: " + nome + "Idade: " + idade);
    }
    public class calculadora{
        Calculadora calculadora = new Calculadora();
        public void calcular(){
            System.out.println("resultado: " + calculadora.multiplicar(4, 4));

        }
    }


}
