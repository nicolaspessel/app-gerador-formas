package main.formas;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Comparator;
import java.util.Objects;

public abstract class Forma {

    public static final Comparator<Forma> POR_AREA =
            Comparator.comparingDouble(Forma::calcularArea);

    protected final int x;
    protected final int y;
    protected final Color cor;

    protected Forma(int x, int y, Color cor) {
        this.x = x;
        this.y = y;
        this.cor = Objects.requireNonNull(cor, "cor não pode ser nula");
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

    public abstract String getNome();

    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    public abstract void desenhar(Graphics g);

    protected static int validarPositivo(int valor, String nome) {
        if (valor <= 0) {
            throw new IllegalArgumentException(
                    nome + " deve ser maior que zero (recebido: " + valor + ")");
        }
        return valor;
    }
}