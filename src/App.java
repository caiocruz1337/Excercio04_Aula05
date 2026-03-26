// Caio Augusto Vicente da Cruz
// 1261936785

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Digite N: ");
    int N = scanner.nextInt();
    
    if (N < 0 || N == 0) {
        System.out.println("Valor inválido. N deve ser maior que zero.");
    }
    int contador = 1;

    while (contador <= N) {
        System.out.println(contador);
        contador++;
    }
    System.out.println("Contagem concluída.");

       scanner.close();
    }

}
