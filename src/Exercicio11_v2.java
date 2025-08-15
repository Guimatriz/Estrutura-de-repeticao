import java.util.Scanner;

public class Exercicio11_v2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int valor;
        int total = 0;

        System.out.print("Valor inteiro e positivo --> ");
        valor = in.nextInt();
        if(valor <= 0) {
            System.out.println("o valor deve ser inteiro e positivo");
        }
        else {
            for(int cont = 2; cont < valor; cont++) {
                if(valor % cont == 0) {
                    total++;
                    break;
                }
            }
            if(total == 0) {
                System.out.println("É primo");
            }
            else {
                System.out.println("Não é primo");
            }
        }
    }
}
