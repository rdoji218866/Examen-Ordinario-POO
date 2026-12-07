package modelo;

import modelo.jugador.buenos.Guerrero;
import modelo.jugador.buenos.Mago;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonajesTest {

    @Test
    void guerreroAtacaConFuerzaMasDosVecesNivel() {
        Guerrero g = new Guerrero("Santos", 5, 10);
        assertEquals(20, g.atacar()); // 10 + 2 * 5
    }

    @Test
    void magoAtacaYGastaMana() {
        Mago m = new Mago("Ramon", 1, 10, 10);
        assertEquals(21, m.atacar()); // 2* 10 + 1
    }

    @Test
    void magoSinManaAtacaCero() {
        Mago m = new Mago("Ramoncito", 1, 5, 10);
        assertEquals(0, m.atacar());
    }
}
