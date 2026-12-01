import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ArquivoJSON {

    public static void salvar(ArrayList<Produto> produtos){
        try {
            PrintWriter escritor = new PrintWriter(new FileWriter("loja.json"));
            escritor.println("[");
            for (int i = 0; i < produtos.size(); i++) {
                Produto p = produtos.get(i);
                String linha = "  {\"tipo\":\"" + p.getTipo() + "\",";
                linha += "\"nome\":\"" + limpar(p.getNome()) + "\",";
                linha += "\"preco\":" + p.getPreco() + ",";
                linha += "\"estoque\":" + p.getEstoque() + ",";
                linha += "\"extra\":\"" + limpar(p.getExtra()) + "\"}";
                if (i < produtos.size() - 1) {
                    linha += ",";
                }
                escritor.println(linha);
            }
            escritor.println("]");
            escritor.close();
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public static ArrayList<Produto> carregar(){
        ArrayList<Produto> produtos = new ArrayList<>();
        File arquivo = new File("loja.json");

        if (!arquivo.exists()) {
            return produtos;
        }

        try {
            BufferedReader leitor = new BufferedReader(new FileReader(arquivo));
            String linha = leitor.readLine();
            while (linha != null) {
                if (linha.contains("\"tipo\"")) {
                    String[] partes = linha.split("\"");
                    String tipo = partes[3];
                    String nome = partes[7];
                    double preco = Double.parseDouble(soNumero(partes[10]));
                    int estoque = Integer.parseInt(soNumero(partes[12]));
                    String extra = partes[15];

                    if (tipo.equals("Jogo")) {
                        produtos.add(new Jogo(nome, preco, estoque, extra));
                    } else if (tipo.equals("Console")) {
                        produtos.add(new Console(nome, preco, estoque, extra));
                    } else if (tipo.equals("Acessorio")) {
                        produtos.add(new Acessorio(nome, preco, estoque, extra));
                    }
                }
                linha = leitor.readLine();
            }
            leitor.close();
        } catch (Exception e) {
            System.out.println("Erro ao ler: " + e.getMessage());
        }
        return produtos;
    }

    private static String limpar(String texto){
        texto = texto.replace("\"", "");
        texto = texto.replace("\\", "");
        return texto;
    }

    private static String soNumero(String texto){
        texto = texto.replace(":", "");
        texto = texto.replace(",", "");
        return texto;
    }
}
