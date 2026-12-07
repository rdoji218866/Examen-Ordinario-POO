package interfaz;

import modelo.accion.Equipo;
import modelo.accion.Mazmorra;
import modelo.arsenal.Arma;
import modelo.arsenal.Pocion;
import modelo.jugador.Personaje;
import modelo.jugador.buenos.Arquero;
import modelo.jugador.buenos.Guerrero;
import modelo.jugador.buenos.Mago;
import modelo.jugador.buenos.Vengador;
import modelo.jugador.malos.Dragon;
import modelo.jugador.malos.Orco;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        Mago mago1 = new Mago("Ramon",10,100,30);
        Arquero arquero1 = new Arquero("Memin",20,30,10);
        Guerrero guerre1 = new Guerrero("Santos", 12, 10);

        System.out.println("Se creo un mago, un arquero y un guerrero");

        Pocion vida1 = new Pocion(10,30);
        Pocion vida2 = new Pocion(20,40);
        Arma arma1 = new Arma(40,15,20);

        System.out.println("Se crearon dos pociones y un arma\n");

        mago1.accederInventario().tomarObjeto(vida1);
        arquero1.accederInventario().tomarObjeto(vida2);

        //Excedo la capacidad del inventario
        try {
            arquero1.accederInventario().tomarObjeto(arma1);
        } catch (RuntimeException e) {
            System.out.println("Error: "+ e.getMessage());
        }
        guerre1.accederInventario().tomarObjeto(arma1);

        System.out.println();
        System.out.println("Crear un ecuipo para entrar a la mazamorra lol");

        Equipo equipo1 = new Equipo();
        equipo1.agregarIntegrante(mago1);
        equipo1.agregarIntegrante(arquero1);
        equipo1.agregarIntegrante(guerre1);
        try {
            Guerrero colado = new Guerrero("Vane",10,1);
            equipo1.agregarIntegrante(colado);
        } catch (RuntimeException e) {
            System.out.println("Error: "+ e.getMessage());
        }

        System.out.println();
        Orco cuasimodo = new Orco("cuasi",30);
        Dragon dragona = new Dragon("Lely",50);

        List<Personaje> malos = new ArrayList<>();
        malos.add(cuasimodo);
        malos.add(dragona);

        Mazmorra mazamorraLol = new Mazmorra<>(equipo1, malos);

        System.out.println("========== RONDA 1 ==========");
        mazamorraLol.ejecutaRonda(guerre1, cuasimodo);
        mazamorraLol.ejecutaRonda(cuasimodo, mago1);
        mazamorraLol.ejecutaRonda(dragona, guerre1);

        System.out.println("========== RONDA 2 ==========");
        mazamorraLol.ejecutaRonda(arquero1, dragona);
        mazamorraLol.ejecutaRonda(cuasimodo, mago1);
        mazamorraLol.ejecutaRonda(dragona, guerre1);


        System.out.println("========== RONDA 3 ==========");
        //el mago usa pocion
        System.out.println(mago1.devolverNombre() + " tiene " + mago1.devolverVidaActual() + " de vida y toma una pocion");
        mazamorraLol.ejecutaRonda(mago1, cuasimodo, vida1);
        mazamorraLol.ejecutaRonda(guerre1, cuasimodo);

        //el guerreroooooooooo
        mazamorraLol.ejecutaRonda(cuasimodo, guerre1);
        try {
            mazamorraLol.ejecutaRonda(dragona, guerre1);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // murio el guerrero
        System.out.println(guerre1.devolverNombre() + " fue eliminado XD");

        try {
            guerre1.accederInventario();
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        mazamorraLol.consultarObjetosSuelo();
        System.out.println();

        System.out.println("========== RONDA 4 ==========");
        mazamorraLol.ejecutaRonda(mago1, cuasimodo);
        mazamorraLol.ejecutaRonda(arquero1, dragona);

        // fin mazamorra
        System.out.println("========== FIN DE LA MAZMORRA ==========");
        // Guardo a los sobrevivientes antes de que el equipo se disuelva
        List<Vengador> sobrevivientes = new ArrayList<>(equipo1.devolverIntegrantes());
        try {
            mazamorraLol.termino();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Integrantes en el equipo disuelto: " + equipo1.devolverIntegrantes().size());
        System.out.println("Pero los sobrevivientes siguen existiendo:");
        for (Vengador x : sobrevivientes) {
            System.out.println("- " + x.devolverNombre() + " (vida: " + x.devolverVidaActual() + ", vivo: " + x.estaVivo() + ")");
        }
        System.out.println();

        System.out.println("Se forma un equipo nuevo con los sobrevivientes");
        Equipo equipo2 = new Equipo();
        for (Vengador x : sobrevivientes) {
            equipo2.agregarIntegrante(x);
        }
        equipo2.mostrarIntegrantes();
        System.out.println();

        mazamorraLol.consultarHistorial();
    }
}
