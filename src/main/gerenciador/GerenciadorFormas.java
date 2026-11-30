package main.gerenciador;

import main.formas.Forma;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class GerenciadorFormas {
    private final List<Forma> formas = new ArrayList<>();

    public void addForma(Forma forma) {
        Objects.requireNonNull(forma, "forma não pode ser nula");
        formas.add(forma);
        formas.sort(Forma.POR_AREA);
    }

    public List<Forma> getFormas() {
        return Collections.unmodifiableList(formas);
    }

    public int quantidadeFormas() {
        return formas.size();
    }

    public void limpar() {
        formas.clear();
    }

    public void imprimirFormasComCores() {
        System.out.println("=== Formas ordenadas por área ===");
        for (int i = 0; i < formas.size(); i++) {
            Forma f = formas.get(i);
            System.out.printf(
                    "%d. %s | Cor: %s | Posição: (%d, %d) | Área: %.2f | Perímetro: %.2f%n",
                    i + 1,
                    f.getNome(),
                    formatarCor(f.getCor()),
                    f.getX(),
                    f.getY(),
                    f.calcularArea(),
                    f.calcularPerimetro()
            );
        }
    }

    private String formatarCor(Color cor) {
        if (Color.RED.equals(cor)) return "Vermelho";
        if (Color.BLUE.equals(cor)) return "Azul";
        if (Color.GREEN.equals(cor)) return "Verde";
        if (Color.YELLOW.equals(cor)) return "Amarelo";
        if (Color.BLACK.equals(cor)) return "Preto";
        return String.format("RGB(%d, %d, %d)", cor.getRed(), cor.getGreen(), cor.getBlue());
    }
}