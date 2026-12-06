package pt.ipluso.saed.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ipluso.saed.model.Venda;

/**
 * Implementação da interface AnaliseDados.
 * Calcula estatísticas sobre uma lista de vendas e gera relatório.
 */
public class AnaliseVendas implements AnaliseDados {

    private List<Venda> vendas;

    public AnaliseVendas(List<Venda> vendas) {
        if (vendas == null) {
            this.vendas = new ArrayList<>();
        } else {
            this.vendas = vendas;
        }
    }

    public List<Venda> getVendas() {
        return vendas;
    }

    public void setVendas(List<Venda> vendas) {
        if (vendas == null) {
            this.vendas = new ArrayList<>();
        } else {
            this.vendas = vendas;
        }
    }

    @Override
    public double calcularTotal() {
        double total = 0.0;
        for (Venda v : vendas) {
            total += v.calcularValorFinal();
        }
        return total;
    }

    @Override
    public double calcularMedia() {
        if (vendas.isEmpty()) {
            return 0.0;
        }
        return calcularTotal() / vendas.size();
    }

    @Override
    public double calcularMaximo() {
        if (vendas.isEmpty()) {
            return 0.0;
        }
        double max = vendas.get(0).calcularValorFinal();
        for (int i = 1; i < vendas.size(); i++) {
            double atual = vendas.get(i).calcularValorFinal();
            if (atual > max) {
                max = atual;
            }
        }
        return max;
    }

    @Override
    public double calcularMinimo() {
        if (vendas.isEmpty()) {
            return 0.0;
        }
        double min = vendas.get(0).calcularValorFinal();
        for (int i = 1; i < vendas.size(); i++) {
            double atual = vendas.get(i).calcularValorFinal();
            if (atual < min) {
                min = atual;
            }
        }
        return min;
    }

    @Override
    public int contarRegistos() {
        return vendas.size();
    }

    /**
     * Calcula o total de vendas agrupado por categoria.
     * @return mapa com categoria e respetivo total
     */
    public Map<String, Double> calcularTotalPorCategoria() {
        Map<String, Double> totais = new HashMap<>();
        for (Venda v : vendas) {
            String cat = v.getCategoria();
            double valorFinal = v.calcularValorFinal();
            if (totais.containsKey(cat)) {
                totais.put(cat, totais.get(cat) + valorFinal);
            } else {
                totais.put(cat, valorFinal);
            }
        }
        return totais;
    }

    /**
     * Soma a quantidade total de produtos vendidos.
     * @return quantidade total
     */
    public int calcularQuantidadeTotal() {
        int total = 0;
        for (Venda v : vendas) {
            total += v.getQuantidade();
        }
        return total;
    }

    /**
     * Filtra vendas com valor final acima do valor mínimo.
     * Demonstra Sobrecarga de Métodos (versão com 1 parâmetro).
     */
    public List<Venda> filtrarPorValor(double valorMinimo) {
        List<Venda> resultado = new ArrayList<>();
        for (Venda v : vendas) {
            if (v.calcularValorFinal() >= valorMinimo) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    /**
     * Filtra vendas com valor final entre dois limites.
     * Demonstra Sobrecarga de Métodos (versão com 2 parâmetros).
     */
    public List<Venda> filtrarPorValor(double valorMinimo, double valorMaximo) {
        List<Venda> resultado = new ArrayList<>();
        for (Venda v : vendas) {
            double vf = v.calcularValorFinal();
            if (vf >= valorMinimo && vf <= valorMaximo) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    /**
     * Filtra vendas por categoria (ignora maiúsculas/minúsculas).
     */
    public List<Venda> filtrarPorCategoria(String categoria) {
        List<Venda> resultado = new ArrayList<>();
        if (categoria == null) {
            return resultado;
        }
        for (Venda v : vendas) {
            if (v.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    @Override
    public String gerarRelatorio() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("   RELATÓRIO DE ANÁLISE DE VENDAS\n");
        sb.append("=========================================\n\n");

        sb.append("Número total de registos : ").append(contarRegistos()).append("\n");
        sb.append("Quantidade total vendida : ").append(calcularQuantidadeTotal()).append("\n");
        sb.append(String.format("Valor total de vendas    : %.2f%n", calcularTotal()));
        sb.append(String.format("Média de vendas          : %.2f%n", calcularMedia()));
        sb.append(String.format("Venda máxima             : %.2f%n", calcularMaximo()));
        sb.append(String.format("Venda mínima             : %.2f%n", calcularMinimo()));

        sb.append("\n--- Total por categoria ---\n");
        Map<String, Double> porCategoria = calcularTotalPorCategoria();
        for (Map.Entry<String, Double> entry : porCategoria.entrySet()) {
            sb.append(String.format("  %-15s : %.2f%n", entry.getKey(), entry.getValue()));
        }

        sb.append("\n--- Detalhe das vendas (polimorfismo em ação) ---\n");
        // Demonstração CLARA de polimorfismo:
        // a mesma List<Venda> contém VendaOnline e VendaFisica,
        // e o Java chama dinamicamente o toString() e getTipoVenda() certo.
        for (Venda v : vendas) {
            sb.append(v.toString()).append("\n");
        }

        sb.append("\n=========================================\n");
        sb.append("           FIM DO RELATÓRIO\n");
        sb.append("=========================================\n");
        return sb.toString();
    }
}