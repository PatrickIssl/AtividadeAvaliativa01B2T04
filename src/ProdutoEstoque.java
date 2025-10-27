import java.util.Scanner;

public class ProdutoEstoque {
    private String nome;
    private int quantidade;


    public ProdutoEstoque() {}

    public ProdutoEstoque(String nome, int quantidade) {
        setNome(nome);
        setQuantidade(quantidade);
    }

    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("ERRO: Nome do produto não pode ser vazio!");
            this.nome = null;
            return;
        }
        this.nome = nome.trim();
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            System.out.println("ERRO: Quantidade não pode ser negativa!");
            return;
        }
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("ERRO: Quantidade a adicionar deve ser maior que 0!");
            return;
        }
        this.quantidade += qtd;
        System.out.printf("Adicionado %d unidade(s). Estoque atual: %d%n", qtd, this.quantidade);
    }

    public void removerEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("ERRO: Quantidade a remover deve ser maior que 0!");
            return;
        }
        if (qtd > this.quantidade) {
            System.out.printf("ERRO: Não há estoque suficiente! Disponível: %d%n", this.quantidade);
            return;
        }
        this.quantidade -= qtd;
        System.out.printf("Removido %d unidade(s). Estoque atual: %d%n", qtd, this.quantidade);
    }

    public void exibir() {
        if (nome == null) {
            System.out.println("Produto inválido (nome vazio).");
            return;
        }
        System.out.printf("Produto: %s | Quantidade em estoque: %d%n", nome, quantidade);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CONTROLE DE ESTOQUE ===");
        System.out.print("Nome do produto: ");
        String nome = sc.nextLine();

        System.out.print("Quantidade inicial: ");
        String qtdStr = sc.nextLine();

        ProdutoEstoque produto = new ProdutoEstoque();
        produto.setNome(nome);

        try {
            int qtdInicial = Integer.parseInt(qtdStr);
            produto.setQuantidade(qtdInicial);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Quantidade deve ser um número inteiro!");
        }

        System.out.print("\nAdicionar ao estoque (quantidade): ");
        String addStr = sc.nextLine();
        try {
            int add = Integer.parseInt(addStr);
            produto.adicionarEstoque(add);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Valor inválido para adicionar.");
        }

        System.out.print("Remover do estoque (quantidade): ");
        String remStr = sc.nextLine();
        try {
            int rem = Integer.parseInt(remStr);
            produto.removerEstoque(rem);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Valor inválido para remover.");
        }

        System.out.println("\n=== ESTOQUE FINAL ===");
        produto.exibir();

        sc.close();
    }
}