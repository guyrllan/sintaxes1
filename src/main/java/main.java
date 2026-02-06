import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String nome;

        System.out.print("Digite o seu nome: ");
        nome = scanner.nextLine();

        System.out.println("Meu nome é: " + nome);

        System.out.print("Digite o valor da nota 1: ");
        double n1 = scanner.nextDouble();

        System.out.print("Digite o valor da nota 2: ");
        double n2 = scanner.nextDouble();

        System.out.print("Digite o valor da nota 3: ");
        double n3 = scanner.nextDouble();

        System.out.print("Digite o valor da nota 4: ");
        double n4 = scanner.nextDouble();


        double media = (n1 + n2 + n3 + n4)/ 4.0;
        System.out.print("minha media é" + media);

        //if -> se, else if -> senão se, else -> senão

        if (media >= 6.0) {

            System.out.println("Aprovado!!!");

        } else if (media > 5.0) {

            System.out.println("Recuperação");

        } else {

            System.out.println("Reprovado.");

        }






    }
}
