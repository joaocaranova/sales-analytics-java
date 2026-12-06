package pt.ipluso.saed.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import pt.ipluso.saed.controller.VendaController;
import pt.ipluso.saed.model.FormatoDadosInvalidoException;
import pt.ipluso.saed.model.Venda;

/**
 * Interface gráfica principal da aplicação SAED.
 * Usa Java Swing com componentes básicos.
 */
public class JanelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private VendaController controller;

    private JButton btnCarregar;
    private JButton btnAnalisar;
    private JButton btnFiltrar;
    private JButton btnExportar;
    private JTextArea areaTexto;

    public JanelaPrincipal() {
        super("SAED - Sistema de Análise Exploratória de Vendas");
        this.controller = new VendaController();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Painel de botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btnCarregar = new JButton("Carregar CSV");
        btnAnalisar = new JButton("Executar Análise");
        btnFiltrar = new JButton("Filtrar Vendas");
        btnExportar = new JButton("Exportar Relatório");

        painelBotoes.add(btnCarregar);
        painelBotoes.add(btnAnalisar);
        painelBotoes.add(btnFiltrar);
        painelBotoes.add(btnExportar);

        // Área de texto
        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaTexto);

        add(painelBotoes, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Eventos
        btnCarregar.addActionListener(e -> carregarCSV());
        btnAnalisar.addActionListener(e -> executarAnalise());
        btnFiltrar.addActionListener(e -> filtrarVendas());
        btnExportar.addActionListener(e -> exportarRelatorio());
    }

    private void carregarCSV() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Escolher ficheiro CSV");
        int resultado = chooser.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File ficheiro = chooser.getSelectedFile();
            try {
                controller.carregarDados(ficheiro);
                StringBuilder sb = new StringBuilder();
                sb.append("Ficheiro carregado com sucesso: ").append(ficheiro.getName()).append("\n");
                sb.append("Número de registos: ").append(controller.getVendas().size()).append("\n\n");
                sb.append("--- Dados carregados ---\n");
                for (Venda v : controller.getVendas()) {
                    sb.append(v.toString()).append("\n");
                }
                areaTexto.setText(sb.toString());
            } catch (FormatoDadosInvalidoException ex) {
                JOptionPane.showMessageDialog(this,
                        "Formato inválido no CSV:\n" + ex.getMessage(),
                        "Erro de formato", JOptionPane.ERROR_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao ler o ficheiro:\n" + ex.getMessage(),
                        "Erro de I/O", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Erro inesperado:\n" + ex.getMessage(),
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void executarAnalise() {
        String relatorio = controller.executarAnalise();
        areaTexto.setText(relatorio);
    }

    private void filtrarVendas() {
        if (controller.getVendas() == null || controller.getVendas().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Carregue primeiro um ficheiro CSV.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] opcoes = {"Valor mínimo", "Intervalo de valores", "Categoria"};
        int escolha = JOptionPane.showOptionDialog(this,
                "Escolha o tipo de filtro:",
                "Filtrar Vendas",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, opcoes, opcoes[0]);

        try {
            List<Venda> resultado = null;
            if (escolha == 0) {
                String s = JOptionPane.showInputDialog(this, "Valor mínimo:");
                if (s == null) return;
                double min = Double.parseDouble(s.trim());
                resultado = controller.filtrarPorValor(min);
            } else if (escolha == 1) {
                String sMin = JOptionPane.showInputDialog(this, "Valor mínimo:");
                if (sMin == null) return;
                String sMax = JOptionPane.showInputDialog(this, "Valor máximo:");
                if (sMax == null) return;
                double min = Double.parseDouble(sMin.trim());
                double max = Double.parseDouble(sMax.trim());
                resultado = controller.filtrarPorValor(min, max);
            } else if (escolha == 2) {
                String cat = JOptionPane.showInputDialog(this, "Categoria:");
                if (cat == null) return;
                resultado = controller.filtrarPorCategoria(cat);
            } else {
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("--- Resultado do filtro ---\n");
            sb.append("Total de vendas encontradas: ").append(resultado.size()).append("\n\n");
            for (Venda v : resultado) {
                sb.append(v.toString()).append("\n");
            }
            areaTexto.setText(sb.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Valor inválido. Use números (ex.: 50.5).",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportarRelatorio() {
        if (controller.getVendas() == null || controller.getVendas().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Carregue primeiro um ficheiro CSV.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar relatório");
        chooser.setSelectedFile(new File("relatorio.txt"));
        int resultado = chooser.showSaveDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File ficheiro = chooser.getSelectedFile();
            try {
                controller.exportarRelatorio(ficheiro);
                JOptionPane.showMessageDialog(this,
                        "Relatório exportado com sucesso para:\n" + ficheiro.getAbsolutePath(),
                        "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao exportar relatório:\n" + ex.getMessage(),
                        "Erro de I/O", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}