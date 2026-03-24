import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String continuar;

        do {
            // 📥 Entradas
            System.out.print("\nCusto do produto: ");
            double produto = scanner.nextDouble();

            //System.out.print("Custo da embalagem: ");
            double embalagem = 2;

            System.out.print("Lucro desejado: ");
            double lucro = scanner.nextDouble();

            //System.out.print("Taxa do cartão (%): ");
            double taxaCartao = 5 / 100;

            double custoBase = produto + embalagem  ;

           // 🔁 Chute inicial
            double preco = custoBase + lucro;

            double taxaPercentual = 0;
            double taxaFixa = 0;

            // 🔁 Loop até encontrar o preço correto
            while (true) {

                double[] taxa = calcularTaxaShopee( preco);

                taxaPercentual = taxa[0] + taxaCartao; // soma com taxa do cartão
                taxaFixa = taxa[1];

                double novoPreco = (custoBase + lucro + taxaFixa) / (1 - taxaPercentual);

                // 🔍 Verifica se estabilizou
                if (Math.abs(novoPreco - preco) < 0.01) {
                    preco = novoPreco;
                    break;
                }

                preco = novoPreco;
            }

            // 📊 Cálculos finais
            double valorTaxas = preco * taxaPercentual + taxaFixa;
            double valorLiquido = preco - valorTaxas;
            double lucroReal = valorLiquido - custoBase;

            // 📤 Saída
            System.out.println("\n===== RESULTADO =====");
            System.out.println("Preço ideal: R$ " + String.format("%.2f", preco));
            System.out.println("Taxas totais: R$ " + String.format("%.2f", valorTaxas));
            System.out.println("Valor líquido: R$ " + String.format("%.2f", valorLiquido));
            System.out.println("Lucro real: R$ " + String.format("%.2f", lucroReal));

            // 🔁 Repetição
            System.out.print("\nDeseja calcular novamente? (s/n): ");
            continuar = scanner.next();

        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("\nPrograma encerrado.");
        scanner.close();
    }

    // 📊 Função que calcula a taxa da Shopee baseada no preço
    public static double[] calcularTaxaShopee(double preco) {

        double taxaPercentual;
        double taxaFixa;

        if (preco <= 79.99) {
            taxaPercentual = 0.20;
            taxaFixa = 4;
        } else if (preco <= 99.99) {
            taxaPercentual = 0.14;
            taxaFixa = 16;
        } else if (preco <= 199.99) {
            taxaPercentual = 0.14;
            taxaFixa = 20;
        } else {
            taxaPercentual = 0.14;
            taxaFixa = 26;
        }

        return new double[]{taxaPercentual, taxaFixa};
    }
}