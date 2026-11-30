package main.formas;

import java.awt.Color;
import java.awt.Graphics;

public class Circulo extends Forma {
    private final int raio;

    public Circulo(int x, int y, int raio, Color cor) {
        super(x, y, cor);
        this.raio = validarPositivo(raio, "raio");
    }

    public int getRaio() {
        return raio;
    }

    @Override
    public String getNome() {
        return "Círculo";
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }

    @Override
    public void desenhar(Graphics g) {
        int diametro = raio * 2;
        g.setColor(cor);
        g.fillOval(x, y, diametro, diametro);
    }
}