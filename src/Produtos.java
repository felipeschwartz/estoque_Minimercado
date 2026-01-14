import java.util.ArrayList;

public class Produtos {
    private int codigo;
    private String descricao;
    private double preco;
    private int quantidadeEstoque;

    //Construtores:
    public Produtos(int codigo, String descricao, double preco, int quantidadeEstoque){
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    //Getters and Setters:
    public int getCodigo(){
        return codigo;
    }

    public String getDescricao(){
        return descricao;
    }

    public double getPreco(){
        return preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void repor(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida para reposição.");
            return;
        }
        this.quantidadeEstoque += quantidade;
    }

    public boolean vender(int quantidade) {
        if (quantidade <= 0 || quantidade > this.quantidadeEstoque) {
            return false; // não deixa ficar negativo
        }
        this.quantidadeEstoque -= quantidade;
        return true;
    }

    @Override
    public String toString(){
        return "=== Código: " + codigo + "===" +
                "\nDescrição do Produto: " + descricao +
                "\nPreço: R$ " + preco +
                "\nQuantidade disponível em Estoque: " + quantidadeEstoque +
                "\nValor Total em estoque do produto: " + (quantidadeEstoque*preco);
    }
}
