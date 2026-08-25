package test;

import entidades.Alien;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AlienTest {

    @Test
    public void testAjusteTamanioMinimoYMaximo() {
        // Validación de ajuste automático a 5 cm
        Alien alienMin = new Alien(1, "Rojo");
        assertEquals(5, alienMin.getTamanio());
        assertEquals(1.0, alienMin.getPrecioCuerpo(), 0.001); // 20% de 5 = 1.0

        // Validación de ajuste automático a 30 cm
        Alien alienMax = new Alien(50, "Negro");
        assertEquals(30, alienMax.getTamanio());
        assertEquals(6.0, alienMax.getPrecioCuerpo(), 0.001); // 20% de 30 = 6.0
    }

    @Test
    public void testCalculoPreciosBase() {
        Alien alien = new Alien(20, "Verde");
        assertEquals(4.0, alien.getPrecioCuerpo(), 0.001); // 20% de 20
        assertEquals(2.0, alien.getPrecioExtremidad(), 0.001); // 10% de 20
        assertEquals(1.0, alien.getPrecioOjo(), 0.001); // 5% de 20
    }

    @Test
    public void testLimiteExtremidadesMaximo10() {
        Alien alien = new Alien(10, "Amarillo");
        assertTrue(alien.agregarBrazos(4));
        assertTrue(alien.agregarPiernas(4)); // Total 8 extremidades

        // Intentar agregar 3 piernas más excedería el límite (8 + 3 = 11 > 10)
        assertFalse(alien.agregarPiernas(3));

        // Agregar exactamente 2 piernas para llegar al límite de 10
        assertTrue(alien.agregarPiernas(2));
    }

    @Test
    public void testRestriccionOjosSegunTamanio() {
        // Rango 5 - 10 cm: Máximo 3 ojos
        Alien alienPequenio = new Alien(8, "Blanco");
        assertTrue(alienPequenio.agregarOjos(2));
        assertFalse(alienPequenio.agregarOjos(2)); // 2 + 2 = 4 (> 3)
        assertEquals(2, alienPequenio.getNumeroOjos());

        // Rango >20 - 30 cm: Máximo 7 ojos
        Alien alienGrande = new Alien(25, "Naranja");
        assertTrue(alienGrande.agregarOjos(7));
        assertFalse(alienGrande.agregarOjos(1)); // 7 + 1 = 8 (> 7)
    }

    @Test
    public void testCalculoPrecioTotal() {
        // Alien de 20 cm: Cuerpo = $4.00, Extremidad = $2.00 c/u, Ojo = $1.00 c/u
        Alien alien = new Alien(20, "Plateado");
        alien.agregarBrazos(2); // 2 * $2.00 = $4.00
        alien.agregarPiernas(2); // 2 * $2.00 = $4.00
        alien.agregarOjos(3); // 3 * $1.00 = $3.00

        // Total esperado: 4.00 (cuerpo) + 8.00 (extremidades) + 3.00 (ojos) = $15.00
        assertEquals(15.00, alien.getPrecioTotal(), 0.001);
    }
}