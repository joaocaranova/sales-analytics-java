package pt.ipluso.saed.model;

/**
 * Representa uma venda realizada numa loja física.
 * Demonstra Herança ao estender Venda.
 */
public class VendaFisica extends Venda {

    private String loja;

    public VendaFisica(String produto, String categoria, double valor,
                       int quantidade, String data, String loja) {
        super(produto, categoria, valor, quantidade, data);
        this.loja = loja;
    }

    public String getLoja() {
        return loja;
    }

    public void setLoja(String loja) {
        this.loja = loja;
    }

    @Override
    public String getTipoVenda() {
        return "Física";
    }

    @Override
    public String toString() {
        return "[Física] " + getProduto() +
                " | Categoria: " + getCategoria() +
                " | Valor: " + getValor() +
                " | Qtd: " + getQuantidade() +
                " | Data: " + getData() +
                " | Loja: " + loja;
    }
}