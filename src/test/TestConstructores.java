package test;

import entidades.Alien;

public class TestConstructores {
    public static void main(String[] args) {
        // Alien 1: Tamaño dentro de rango válido (15 cm)
        Alien alien1 = new Alien(15, "Verde Neón");
        alien1.agregarBrazos(2);
        alien1.agregarPiernas(2);
        alien1.agregarOjos(4);
        alien1.imprimir();

        // Alien 2: Tamaño menor al mínimo (2 cm -> debe ajustarse a 5 cm)
        Alien alienMenor = new Alien(2, "Azul");
        alienMenor.agregarBrazos(2);
        alienMenor.agregarOjos(3);
        alienMenor.imprimir();

        // Alien 3: Tamaño mayor al máximo (45 cm -> debe ajustarse a 30 cm)
        Alien alienMayor = new Alien(45, "Púrpura");
        alienMayor.agregarBrazos(4);
        alienMayor.agregarPiernas(4);
        alienMayor.agregarOjos(7);
        alienMayor.imprimir();
    }
}