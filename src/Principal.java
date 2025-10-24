import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ApiClient apiClient = new ApiClient();
        Conversor conversor = new Conversor();

        boolean continuar = true;

        while (continuar) {
            exibirMenu();
            int opcao = 0;

            try {
                opcao = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite um número válido.");
                scanner.next();
                continue;
            }

            if (opcao == 7) {
                continuar = false;
                continue;
            }

            String moedaBase = "";
            String moedaAlvo = "";

            switch (opcao) {
                case 1: moedaBase = "USD"; moedaAlvo = "BRL"; break;
                case 2: moedaBase = "BRL"; moedaAlvo = "USD"; break;
                case 3: moedaBase = "USD"; moedaAlvo = "EUR"; break;
                case 4: moedaBase = "EUR"; moedaAlvo = "USD"; break;
                case 5: moedaBase = "USD"; moedaAlvo = "JPY"; break;
                case 6: moedaBase = "BRL"; moedaAlvo = "JPY"; break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    continue;
            }

            double valor;
            try {
                System.out.print("Digite o valor que deseja converter: ");
                valor = scanner.nextDouble();
                if (valor <= 0) {
                    System.out.println("O valor deve ser positivo.");
                    continue;
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Valor inválido.");
                scanner.next();
                continue;
            }

            try {
                System.out.println("Buscando taxa de câmbio...");
                String jsonResposta = apiClient.buscarTaxas(moedaBase);

                double taxa = conversor.extrairTaxa(jsonResposta, moedaAlvo);

                double valorConvertido = conversor.calcularConversao(valor, taxa);

                System.out.println("----------------------------------------");
                System.out.printf("Valor: %.2f %s%n", valor, moedaBase);
                System.out.printf("Taxa de Câmbio: 1 %s = %.4f %s%n", moedaBase, taxa, moedaAlvo);
                System.out.printf("Valor Convertido: %.2f %s%n", valorConvertido, moedaAlvo);
                System.out.println("----------------------------------------");

            } catch (IOException | InterruptedException e) {
                System.out.println("Erro de conexão: Não foi possível buscar os dados da API.");
                System.out.println("Detalhe: " + e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Erro no processamento: " + e.getMessage());
            }
        }

        System.out.println("Obrigado por usar o Conversor de Moedas!");
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n******************************************");
        System.out.println("Bem-vindo ao Conversor de Moedas");
        System.out.println("Escolha uma opção de conversão:");
        System.out.println("1) Dólar (USD) => Real (BRL)");
        System.out.println("2) Real (BRL) => Dólar (USD)");
        System.out.println("3) Dólar (USD) => Euro (EUR)");
        System.out.println("4) Euro (EUR) => Dólar (USD)");
        System.out.println("5) Dólar (USD) => Iene (JPY)");
        System.out.println("6) Real (BRL) => Iene (JPY)");
        System.out.println("7) Sair");
        System.out.println("******************************************");
        System.out.print("Digite a opção desejada: ");
    }
}