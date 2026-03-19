import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt", "BR"));
        Scanner scanner = new Scanner(System.in);

        Produto[] catalogo = {
                new Televisao(),
                new Radio(),
                new VideoGame(),
                new Tablet(),
                new Celular()
        };

        Carrinho carrinho = new Carrinho();

        System.out.println("====================================");
        System.out.println("   Bem-vindo à nossa loja virtual!  ");
        System.out.println("====================================");

        boolean executando = true;

        while (executando) {
            exibirMenu(catalogo);

            int opcao = lerInteiro(scanner, "Escolha um produto (0 para finalizar): ");

            if (opcao == 0) {
                executando = false;
            } else if (opcao < 0 || opcao > catalogo.length) {
                System.out.println("Opção inválida. Tente novamente.");
            } else {
                int quantidade = lerInteiro(scanner, "Digite a quantidade desejada: ");

                if (quantidade <= 0) {
                    System.out.println("Quantidade inválida. Digite um número maior que zero.");
                } else {
                    Produto produtoEscolhido = catalogo[opcao - 1];
                    carrinho.adicionarProduto(produtoEscolhido, quantidade);

                    System.out.println(quantidade + " unidade(s) de " + produtoEscolhido.getNome()
                            + " adicionada(s) ao carrinho.");
                }
            }

            System.out.println();
        }

        System.out.println("====================================");
        System.out.println("        COMPRA FINALIZADA");
        System.out.println("====================================");

        if (carrinho.estaVazio()) {
            System.out.println("Nenhum produto foi comprado.");
        } else {
            carrinho.exibirResumo();
        }

        scanner.close();
    }

    private static void exibirMenu(Produto[] catalogo) {
        System.out.println("Produtos disponíveis:");
        for (int i = 0; i < catalogo.length; i++) {
            System.out.printf("%d - %s - R$ %.2f%n",
                    i + 1,
                    catalogo[i].getNome(),
                    catalogo[i].getPreco());
        }
        System.out.println("0 - Finalizar compra");
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite apenas números inteiros.");
            }
        }
    }
}

abstract class Produto {
    private final String nome;
    private final double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public final String getNome() {
        return nome;
    }

    public final double getPreco() {
        return preco;
    }
}

class Televisao extends Produto {
    public Televisao() {
        super("Televisão", 2500.00);
    }
}

class Radio extends Produto {
    public Radio() {
        super("Rádio", 300.00);
    }
}

class VideoGame extends Produto {
    public VideoGame() {
        super("Videogame", 4500.00);
    }
}

class Tablet extends Produto {
    public Tablet() {
        super("Tablet", 1800.00);
    }
}

class Celular extends Produto {
    public Celular() {
        super("Celular", 2200.00);
    }
}

class Carrinho {
    private Produto[] compras;
    private int totalItens;

    public Carrinho() {
        compras = new Produto[10];
        totalItens = 0;
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            if (totalItens == compras.length) {
                compras = Arrays.copyOf(compras, compras.length * 2);
            }
            compras[totalItens] = produto;
            totalItens++;
        }
    }

    public boolean estaVazio() {
        return totalItens == 0;
    }

    public void exibirResumo() {
        Produto[] produtosUnicos = new Produto[5];
        int[] quantidades = new int[5];
        int totalUnicos = 0;
        double valorTotal = 0.0;

        for (int i = 0; i < totalItens; i++) {
            Produto produtoAtual = compras[i];
            valorTotal += produtoAtual.getPreco();

            int indice = buscarProduto(produtosUnicos, totalUnicos, produtoAtual.getNome());

            if (indice == -1) {
                produtosUnicos[totalUnicos] = produtoAtual;
                quantidades[totalUnicos] = 1;
                totalUnicos++;
            } else {
                quantidades[indice]++;
            }
        }

        System.out.println("Produtos comprados:");
        for (int i = 0; i < totalUnicos; i++) {
            double subtotal = produtosUnicos[i].getPreco() * quantidades[i];
            System.out.printf("- %s | Quantidade: %d | Subtotal: R$ %.2f%n",
                    produtosUnicos[i].getNome(),
                    quantidades[i],
                    subtotal);
        }

        System.out.printf("Preço final da compra: R$ %.2f%n", valorTotal);
    }

    private int buscarProduto(Produto[] produtos, int tamanho, String nome) {
        for (int i = 0; i < tamanho; i++) {
            if (produtos[i].getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return -1;
    }
}