//public class pessoa {
    //public String nome;
    //public int idade;

    //public void imprimeTexto(String texto){
        //System.out.println(texto);
    //}
//}


public class Main {
    public static void main(String[] args) {
        // Criando um objeto (instância) da sua classe pessoa
        pessoa p1 = new pessoa();

        // Atribuindo valores
        p1.nome = "Guilhermy";
        p1.idade = 25;

        // Chamando o método que você criou
        p1.imprimeTexto("Olá, o " + p1.nome + " tem " + p1.idade + " anos.");
    }
}