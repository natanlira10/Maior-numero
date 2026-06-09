import java.util.Scanner;

public class maiorNumero {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite dois numeros inteiros: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int maior = Math.max(a, b);

        System.out.println("O maior número é: " + maior );


    }
}
