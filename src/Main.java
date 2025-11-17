import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o nome do produto: ");
        String nomeProduto = input.nextLine();

        System.out.println("Digite o preço unitário: ");
        double precoUnit = input.nextDouble();

        System.out.println("Digite a quantidade comprada: ");
        int quantidadeComprada = input.nextInt();

        double totSDesconto = totalSemDesconto(precoUnit, quantidadeComprada);
        double totCDesconto = totalComDesconto(totSDesconto);
        System.out.println("Produto: " + nomeProduto);
        System.out.println("Quantidade: " + quantidadeComprada);
        System.out.println("Preço unitário %.2f%n: " + precoUnit);
        System.out.printf("Total sem desconto: %.2f%n", totSDesconto);
        System.out.printf("Total com desconto: %.2f%n", totCDesconto);
    }

    public static double totalSemDesconto(double pUnit, int qtd) {
        return pUnit * qtd;
    }

    public static double totalComDesconto(double total) {
        if (total >= 100) {
            return total - (total * 10) / 100;
        } else if (total >= 50) {
            return total - (total * 5) / 100;
        } else {
            return total;
        }

    }


}