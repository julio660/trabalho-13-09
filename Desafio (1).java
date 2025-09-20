import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua idade");
        int idade = sc.nextInt();
        sc.nextLine();

        if (idade < 16) {
            System.out.println("Não pode votar, menor de 16 anos");
        } else {
            System.out.println("Tem titulo de eleitor? (S/N)");
            String titulo = sc.next();

            if (titulo.equalsIgnoreCase("N")) {
                System.out.println("Não pode votar, sem titulo de eleitor");
            }
            else {
                System.out.println("Sua situação esta regularizada? (S/N)");
                String reg = sc.next();

                if (reg.equalsIgnoreCase("N")) {
                    System.out.println("Não pode votar, situação não regularizada");
                } else {
                    System.out.println("Você esta apto para votar");
                }
            }
}