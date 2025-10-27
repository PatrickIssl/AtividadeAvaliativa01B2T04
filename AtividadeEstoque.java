import java.util.Scanner;

public class AtividadeEstoque {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String nome = entrada.nextLine();

        System.out.print("Digite a quantidade inicial: ");
        int quantidade = entrada.nextInt();

        ProdutoEstoque produto = new ProdutoEstoque(nome, quantidade);

        System.out.print("Digite a quantidade para adicionar ao estoque: ");
        int qtdAdicionar = entrada.nextInt();
        produto.adicionarEstoque(qtdAdicionar);

        System.out.print("Digite a quantidade para remover do estoque: ");
        int qtdRemover = entrada.nextInt();
        produto.removerEstoque(qtdRemover);

        System.out.println("\nProduto: " + produto.getNome());
        System.out.println("Quantidade final no estoque: " + produto.getQuantidade());

        entrada.close();
    }
}

class ProdutoEstoque {
    private String nome;
    private int quantidade;

    public ProdutoEstoque(String nome, int quantidade) {
        setNome(nome);
        setQuantidade(quantidade);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            this.nome = "Nome inválido";
        } else {
            this.nome = nome;
        }
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
            this.quantidade = 0;
        }
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            quantidade += qtd;
        }
    }

    public void removerEstoque(int qtd) {
        if (qtd > 0) {
            if (qtd > quantidade) {
                quantidade = 0;
            } else {
                quantidade -= qtd;
            }
        }
    }
}
