package main;

import main.formas.Circulo;
import main.formas.Quadrado;
import main.formas.Triangulo;
import main.gerenciador.GerenciadorFormas;
import main.ui.PainelFormas;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Color;

public class App {
    static void main(String[] args) {
        GerenciadorFormas gerenciador = new GerenciadorFormas();

        // Inserindo em ordem aleatória de áreas
        gerenciador.addForma(new Circulo(10, 10, 40, Color.RED));          // Área ≈ 5026.55
        gerenciador.addForma(new Quadrado(120, 30, 20, Color.BLUE));       // Área = 400.00
        gerenciador.addForma(new Triangulo(160, 80, 30, 20, Color.GREEN)); // Área = 300.00
        gerenciador.addForma(new Quadrado(200, 150, 10, Color.BLACK));     // Área = 100.00

        gerenciador.imprimirFormasComCores();

        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("Gerador de Formas");
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.add(new PainelFormas(gerenciador));
            janela.pack();
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
        });
    }
}