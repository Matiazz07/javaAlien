package test;

import entidades.Alien;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AlienAITest {

    @Test
    public void testEntradasNegativasOInvalidadasEnExtremidades() {
        Alien alien = new Alien(15, "Gris");
        assertFalse(alien.agregarBrazos(0), "No debe permitir agregar 0 brazos");
        assertFalse(alien.agregarBrazos(-3), "No debe permitir cantidades negativas");
        assertFalse(alien.agregarPiernas(-1), "No debe permitir piernas negativas");
        assertFalse(alien.agregarOjos(-2), "No debe permitir ojos negativos");
        assertEquals(0, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
        assertEquals(0, alien.getNumeroOjos());
    }

    @Test
    public void testCasosLimiteFronteraTamanio() {
        // Tamaño en frontera exacta de 10 cm (debe permitir hasta 3 ojos)
        Alien alien10 = new Alien(10, "Cian");
        assertTrue(alien10.agregarOjos(3));
        assertFalse(alien10.agregarOjos(1));

        // Tamaño inmediatamente superior (11 cm -> permite hasta 5 ojos)
        Alien alien11 = new Alien(11, "Magenta");
        assertTrue(alien11.agregarOjos(5));
        assertFalse(alien11.agregarOjos(1));
    }

    @Test
    public void testInmutabilidadDePrecioTotalTrasRechazo() {
        Alien alien = new Alien(20, "Dorado");
        alien.agregarBrazos(4);
        double precioAntes = alien.getPrecioTotal();

        // Intento fallido que supera las 10 extremidades (4 + 8 = 12)
        boolean resultado = alien.agregarPiernas(8);
        assertFalse(resultado);
        
        // El precio total no debe sufrir alteraciones si la operación fue rechazada
        assertEquals(precioAntes, alien.getPrecioTotal(), 0.001);
    }
}