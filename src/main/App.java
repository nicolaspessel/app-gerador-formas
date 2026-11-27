package main;

import main.formas.Circulo;
import main.formas.Quadrado;
import main.formas.Triangulo;
import main.gerenciador.GerenciadorFormas;

import java.awt.Color;

public class App {
    public static void main(String[] args) {
        GerenciadorFormas gerenciador = new GerenciadorFormas();

        // Inserindo em ordem aleatória de áreas
        gerenciador.addForma(new Circulo(10, 10, 40, Color.RED));       // Área ≈ 5026.55
        gerenciador.addForma(new Quadrado(20, 30, 20, Color.BLUE));     // Área = 400.00
        gerenciador.addForma(new Triangulo(5, 5, 30, 20, Color.GREEN));  // Área = 300.00
        gerenciador.addForma(new Quadrado(0, 0, 10, Color.BLACK)); // Área = 100.00

        gerenciador.imprimirFormasComCores();
    }
}