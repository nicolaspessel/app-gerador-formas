package main.formas;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

public class Triangulo extends Forma {
    private final int base;
    private final int altura;

    public Triangulo(int x, int y, int base, int altura, Color cor) {
        super(x, y, cor);
        this.base = base;
        this.altura = altura;
    }

    public int getBase() {
        return base;
    }

    public int getAltura() {
        return altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }

    @Override
    public void desenhar(Graphics g) {
        int[] xs = { x, x + base / 2, x + base };
        int[] ys = { y + altura, y, y + altura };
        Polygon poligono = new Polygon(xs, ys, 3);
        g.setColor(cor);
        g.fillPolygon(poligono);
    }
}