public class Acessorio extends Produto {
    private String consoleCompativel;

    public Acessorio(String nome, double preco, int estoque, String consoleCompativel){
        super(nome, preco, estoque);
        this.consoleCompativel = consoleCompativel;
    }

    @Override
    public double calcularPrecoFinal(){
        return preco;
    }

    @Override
    public String getTipo(){
        return "Acessorio";
    }

    @Override
    public String getExtra(){
        return consoleCompativel;
    }
}
