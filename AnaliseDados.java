package pt.ipluso.saed.service;

/**
 * Interface que define as operações de análise de dados.
 * Demonstra o conceito de Abstração.
 */
public interface AnaliseDados {

    double calcularTotal();

    double calcularMedia();

    double calcularMaximo();

    double calcularMinimo();

    int contarRegistos();

    String gerarRelatorio();
}