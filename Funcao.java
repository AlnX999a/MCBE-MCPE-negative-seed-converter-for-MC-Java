import java.util.Scanner;

public class Funcao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número x (-2^32 < x < 0): ");
        long x = 0;

        try {
            x = Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Digite um número inteiro.");
            scanner.close();
            return;
        }

        long limiteInferior = -4294967296L; // -2^32
        long limiteSuperior = 0L;

        if (x <= limiteInferior || x >= limiteSuperior) {
            System.out.println("Número fora do intervalo permitido.");
        } else {
            long resultado = x + 4294967296L; // 2^32
            System.out.println("f(x) = " + resultado);
        }

        scanner.close();
    }
}