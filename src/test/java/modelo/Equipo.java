package modelo;

import modelo.accion.Equipo;
import modelo.jugador.buenos.Guerrero;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EquipoTest {

    @Test
    void equipoRechazaElCuartoIntegrante() {
        Equipo equipo = new Equipo();
        equipo.agregarIntegrante(new Guerrero("mami", 1, 1));
        equipo.agregarIntegrante(new Guerrero("meme", 1, 1));
        equipo.agregarIntegrante(new Guerrero("mumu", 1, 1));
        assertThrows(IllegalStateException.class,
                () -> equipo.agregarIntegrante(new Guerrero("memin", 1, 1)));
    }

    @Test
    void disolverEquipoConservaALosPersonajes() {
        Guerrero g = new Guerrero("Santos", 1, 1);
        Equipo equipo = new Equipo();
        equipo.agregarIntegrante(g);

        equipo.disolver();

        assertTrue(equipo.devolverIntegrantes().isEmpty());
        assertTrue(g.estaVivo());
    }

}
