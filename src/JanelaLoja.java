import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class JanelaLoja extends JFrame implements ActionListener {

    private ArrayList<Produto> produtos;

    private JComboBox<String> cmbTipo;
    private JTextField txtNome;
    private JTextField txtPreco;
    private JTextField txtEstoque;
    private JTextField txtExtra;
    private JLabel lblExtra;

    private JButton btnCadastrar;
    private JButton btnCarregar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnLimpar;

    private JTable tabela;
    private DefaultTableModel modelo;

    public JanelaLoja(){
        produtos = ArquivoJSON.carregar();

        setTitle("Loja de Games");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelForm = new JPanel(new GridLayout(5, 2, 5, 5));

        cmbTipo = new JComboBox<>(new String[]{"Jogo", "Console", "Acessorio"});
        cmbTipo.addActionListener(this);
        txtNome = new JTextField();
        txtPreco = new JTextField();
        txtEstoque = new JTextField();
        txtExtra = new JTextField();
        lblExtra = new JLabel();

        painelForm.add(new JLabel("Tipo do produto:"));
        painelForm.add(cmbTipo);
        painelForm.add(new JLabel("Nome:"));
        painelForm.add(txtNome);
        painelForm.add(new JLabel("Preço (R$):"));
        painelForm.add(txtPreco);
        painelForm.add(new JLabel("Estoque:"));
        painelForm.add(txtEstoque);
        painelForm.add(lblExtra);
        painelForm.add(txtExtra);
        add(painelForm, BorderLayout.NORTH);

        String[] colunas = {"Tipo", "Nome", "Preço", "Estoque", "Preço final", "Extra"};
        modelo = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modelo);
        tabela.setDefaultEditor(Object.class, null);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel();
        btnCadastrar = new JButton("Cadastrar");
        btnCarregar = new JButton("Carregar selecionado");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar campos");

        btnCadastrar.addActionListener(this);
        btnCarregar.addActionListener(this);
        btnAlterar.addActionListener(this);
        btnExcluir.addActionListener(this);
        btnLimpar.addActionListener(this);

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnCarregar);
        painelBotoes.add(btnAlterar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);
        add(painelBotoes, BorderLayout.SOUTH);

        atualizarRotulo();
        atualizarTabela();
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == cmbTipo) {
            atualizarRotulo();
        } else if (e.getSource() == btnCadastrar) {
            cadastrar();
        } else if (e.getSource() == btnCarregar) {
            carregarSelecionado();
        } else if (e.getSource() == btnAlterar) {
            alterar();
        } else if (e.getSource() == btnExcluir) {
            excluir();
        } else if (e.getSource() == btnLimpar) {
            limparCampos();
        }
    }

    private void atualizarRotulo(){
        String tipo = (String) cmbTipo.getSelectedItem();
        if (tipo.equals("Jogo")) {
            lblExtra.setText("Plataforma:");
        } else if (tipo.equals("Console")) {
            lblExtra.setText("Marca:");
        } else {
            lblExtra.setText("Console compatível:");
        }
    }

    private void atualizarTabela(){
        modelo.setRowCount(0);
        for (Produto p : produtos) {
            String precoNormal = String.format("R$ %.2f", p.getPreco());
            String precoFinal = String.format("R$ %.2f", p.calcularPrecoFinal());
            Object[] linha = {p.getTipo(), p.getNome(), precoNormal, p.getEstoque(), precoFinal, p.getExtra()};
            modelo.addRow(linha);
        }
    }

    private void carregarSelecionado(){
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Clique em uma linha da tabela primeiro!");
            return;
        }
        Produto p = produtos.get(linha);
        cmbTipo.setSelectedItem(p.getTipo());
        txtNome.setText(p.getNome());
        txtPreco.setText(String.valueOf(p.getPreco()));
        txtEstoque.setText(String.valueOf(p.getEstoque()));
        txtExtra.setText(p.getExtra());
    }

    private Produto montarProduto(){
        String nome = txtNome.getText().trim();
        String extra = txtExtra.getText().trim();

        if (nome.isEmpty() || extra.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return null;
        }

        try {
            double preco = Double.parseDouble(txtPreco.getText().trim().replace(",", "."));
            int estoque = Integer.parseInt(txtEstoque.getText().trim());

            if (preco < 0 || estoque < 0) {
                JOptionPane.showMessageDialog(this, "Preço e estoque não podem ser negativos!");
                return null;
            }

            String tipo = (String) cmbTipo.getSelectedItem();
            if (tipo.equals("Jogo")) {
                return new Jogo(nome, preco, estoque, extra);
            } else if (tipo.equals("Console")) {
                return new Console(nome, preco, estoque, extra);
            } else {
                return new Acessorio(nome, preco, estoque, extra);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Preço e estoque precisam ser números!");
            return null;
        }
    }

    private void cadastrar(){
        Produto novo = montarProduto();
        if (novo == null) {
            return;
        }
        produtos.add(novo);
        ArquivoJSON.salvar(produtos);
        atualizarTabela();
        limparCampos();
        JOptionPane.showMessageDialog(this, "Produto cadastrado!");
    }

    private void alterar(){
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela primeiro!");
            return;
        }
        Produto novo = montarProduto();
        if (novo == null) {
            return;
        }
        produtos.set(linha, novo);
        ArquivoJSON.salvar(produtos);
        atualizarTabela();
        limparCampos();
        JOptionPane.showMessageDialog(this, "Produto alterado!");
    }

    private void excluir(){
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela primeiro!");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(this, "Tem certeza que quer excluir?", "Excluir", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            produtos.remove(linha);
            ArquivoJSON.salvar(produtos);
            atualizarTabela();
            limparCampos();
        }
    }

    private void limparCampos(){
        txtNome.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
        txtExtra.setText("");
        tabela.clearSelection();
    }
}
