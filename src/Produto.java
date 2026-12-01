public abstract class Produto {
    protected String nome;
    protected double preco;
    protected int estoque;

    public Produto(String nome, double preco, int estoque){
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome(){
        return nome;
    }

    public double getPreco(){
        return preco;
    }

    public int getEstoque(){
        return estoque;
    }

    public abstract double calcularPrecoFinal();

    public abstract String getTipo();

    public abstract String getExtra();
}
