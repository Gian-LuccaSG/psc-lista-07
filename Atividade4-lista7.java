import java.util.Scanner;

public class ComissaoVendedores {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Array para armazenar a contagem de vendedores em cada faixa salarial
        int[] faixas = new int[9];

        while (true) {
            System.out.print("Digite o valor das vendas brutas do vendedor (ou -1 para encerrar): ");
            double vendas = input.nextDouble();

            if (vendas == -1) break; // encerra o programa

            double salario = 200 + (0.09 * vendas); // calcula o salário total

            // Determina a faixa salarial
            int indice = (int) (salario / 100) - 2;

            if (indice >= 0 && indice < 8)
                faixas[indice]++;
            else
                faixas[8]++; // salários de 1000 ou mais
        }

        // Exibe o resultado
        System.out.println("\nDistribuição de salários:");
        System.out.println("$200 - $299: " + faixas[0]);
        System.out.println("$300 - $399: " + faixas[1]);
        System.out.println("$400 - $499: " + faixas[2]);
        System.out.println("$500 - $599: " + faixas[3]);
        System.out.println("$600 - $699: " + faixas[4]);
        System.out.println("$700 - $799: " + faixas[5]);
        System.out.println("$800 - $899: " + faixas[6]);
        System.out.println("$900 - $999: " + faixas[7]);
        System.out.println("$1000 ou mais: " + faixas[8]);

        input.close();
    }
}