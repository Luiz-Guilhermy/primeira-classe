import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.println("Nome: " + nome + ", idade: " + idade);

        scanner.close();

    }
}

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
