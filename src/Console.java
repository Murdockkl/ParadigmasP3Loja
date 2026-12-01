public class Console extends Produto {
    private String marca;

    public Console(String nome, double preco, int estoque, String marca){
        super(nome, preco, estoque);
        this.marca = marca;
    }

    @Override
    public double calcularPrecoFinal(){
        return preco * 1.05;
    }

    @Override
    public String getTipo(){
        return "Console";
    }

    @Override
    public String getExtra(){
        return marca;
    }
}
