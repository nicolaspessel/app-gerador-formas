package main.formas;

import java.awt.Color;
import java.awt.Graphics;

public class Quadrado extends Forma {
    private final int lado;

    public Quadrado(int x, int y, int lado, Color cor) {
        super(x, y, cor);
        this.lado = validarPositivo(lado, "lado");
    }

    public int getLado() {
        return lado;
    }

    @Override
    public String getNome() {
        return "Quadrado";
    }

    @Override
    public double calcularArea() {
        return (double) lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4.0 * lado;
    }

    @Override
    public void desenhar(Graphics g) {
        g.setColor(cor);
        g.fillRect(x, y, lado, lado);
    }
}