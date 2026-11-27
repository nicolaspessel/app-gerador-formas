package main.formas;

import java.awt.*;

public abstract class Forma implements Comparable<Forma> {
    protected int x;
    protected int y;
    protected Color cor;

    public Forma(int x, int y, Color cor) {
        this.x = x;
        this.y = y;
        this.cor = cor;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Color getCor() {
        return cor;
    }

    public abstract double calcularArea();

    public abstract void desenhar(Graphics g);

    @Override
    public int compareTo(Forma outra) {
        return Double.compare(this.calcularArea(), outra.calcularArea());
    }
}
