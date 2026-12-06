package pt.ipluso.saed.model;

/**
 * Representa uma venda realizada online.
 * Demonstra Herança ao estender Venda.
 */
public class VendaOnline extends Venda {

    private String plataforma;

    public VendaOnline(String produto, String categoria, double valor,
                       int quantidade, String data, String plataforma) {
        super(produto, categoria, valor, quantidade, data);
        this.plataforma = plataforma;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    @Override
    public String getTipoVenda() {
        return "Online";
    }

    @Override
    public String toString() {
        return "[Online] " + getProduto() +
                " | Categoria: " + getCategoria() +
                " | Valor: " + getValor() +
                " | Qtd: " + getQuantidade() +
                " | Data: " + getData() +
                " | Plataforma: " + plataforma;
    }
}