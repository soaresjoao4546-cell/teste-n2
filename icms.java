import java.util.Scanner;

public class Icms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Valor do produto (R$): ");
        double valor = sc.nextDouble();

        System.out.print("Alíquota de ICMS (%): ");
        double aliquota = sc.nextDouble();

        double icms = valor * aliquota / 100;
        double total = valor + icms;

        System.out.println("ICMS: R$ " + icms);
        System.out.println("Total: R$ " + total);
    }
}