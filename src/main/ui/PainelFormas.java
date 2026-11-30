package main.ui;

import main.formas.Forma;
import main.gerenciador.GerenciadorFormas;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;

public class PainelFormas extends JPanel {
    private final GerenciadorFormas gerenciador;

    public PainelFormas(GerenciadorFormas gerenciador) {
        this.gerenciador = gerenciador;
        setPreferredSize(new Dimension(400, 300));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        List<Forma> formas = gerenciador.getFormas();
        // desenha da maior para a menor, para as pequenas ficarem por cima
        for (int i = formas.size() - 1; i >= 0; i--) {
            formas.get(i).desenhar(g);
        }
    }
}