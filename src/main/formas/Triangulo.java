package main.formas;

import java.awt.Color;
import java.awt.Graphics;

public class Triangulo extends Forma {
    private final int base;
    private final int altura;

    public Triangulo(int x, int y, int base, int altura, Color cor) {
        super(x, y, cor);
        this.base = validarPositivo(base, "base");
        this.altura = validarPositivo(altura, "altura");
    }

    public int getBase() {
        return base;
    }

    public int getAltura() {
        return altura;
    }

    @Override
    public String getNome() {
        return "Triângulo";
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }

    @Override
    public double calcularPerimetro() {
        // triângulo com os dois lados iguais medem a hipotenusa de (base/2, altura)
        double lado = Math.hypot(base / 2.0, altura);
        return base + 2 * lado;
    }

    @Override
    public void desenhar(Graphics g) {
        int[] xs = { x, x + base / 2, x + base };
        int[] ys = { y + altura, y, y + altura };
        g.setColor(cor);
        g.fillPolygon(xs, ys, 3);
    }
}