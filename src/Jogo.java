public class Jogo extends Produto {
    private String plataforma;

    public Jogo(String nome, double preco, int estoque, String plataforma){
        super(nome, preco, estoque);
        this.plataforma = plataforma;
    }

    @Override
    public double calcularPrecoFinal(){
        return preco * 0.90;
    }

    @Override
    public String getTipo(){
        return "Jogo";
    }

    @Override
    public String getExtra(){
        return plataforma;
    }
}
