package pt.ipluso.saed.main;

import javax.swing.SwingUtilities;

import pt.ipluso.saed.view.JanelaPrincipal;

/**
 * Entry point da aplicação SAED.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JanelaPrincipal janela = new JanelaPrincipal();
                janela.setVisible(true);
            }
        });
    }
}