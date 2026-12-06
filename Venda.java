package pt.ipluso.saed.model;

/**
 * Classe abstrata que representa uma venda genérica.
 * Serve como superclasse para VendaOnline e VendaFisica.
 * Demonstra os conceitos de Abstração e Encapsulamento.
 */
public abstract class Venda {

    private String produto;
    private String categoria;
    private double valor;
    private int quantidade;
    private String data;

    /**
     * Construtor da classe Venda com validação básica.
     * @param produto Nome do produto
     * @param categoria Categoria do produto
     * @param valor Valor unitário (deve ser >= 0)
     * @param quantidade Quantidade vendida (deve ser > 0)
     * @param data Data da venda
     */
    public Venda(String produto, String categoria, double valor, int quantidade, String data) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor não pode ser negativo.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade tem de ser maior que zero.");
        }
        this.produto = produto;
        this.categoria = categoria;
        this.valor = valor;
        this.quantidade = quantidade;
        this.data = data;
    }

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor não pode ser negativo.");
        }
        this.valor = valor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade tem de ser maior que zero.");
        }
        this.quantidade = quantidade;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    /**
     * Calcula o valor final da venda (valor * quantidade).
     * @return valor total da venda
     */
    public double calcularValorFinal() {
        return valor * quantidade;
    }

    /**
     * Devolve o tipo de venda.
     * Deve ser sobrescrito pelas subclasses.
     * @return texto identificador do tipo de venda
     */
    public abstract String getTipoVenda();

    @Override
    public String toString() {
        return "Venda{" +
                "produto='" + produto + '\'' +
                ", categoria='" + categoria + '\'' +
                ", valor=" + valor +
                ", quantidade=" + quantidade +
                ", data='" + data + '\'' +
                '}';
    }
}