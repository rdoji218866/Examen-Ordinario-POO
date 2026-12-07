package modelo.accion;

import modelo.arsenal.Arma;
import modelo.arsenal.Objeto;
import modelo.arsenal.Pocion;
import modelo.jugador.Personaje;
import modelo.jugador.buenos.Vengador;
import modelo.jugador.malos.Enemigo;

import java.util.ArrayList;
import java.util.List;

public class Mazmorra<Enemigos> {
    private Equipo equipo;
    private final List<String> historial;
    private List<Objeto> suelo;
    private List<Personaje> malos;

    public Mazmorra(Equipo equipo, List<Personaje> malos){
        if(equipo.devolverIntegrantes().isEmpty()){
            throw new IllegalArgumentException("El equipo esta vacio.");
        }
        if(malos.isEmpty()){
            throw new IllegalArgumentException("La lista de malos esta vacia.");
        }
        this.equipo = equipo;
        this.malos = malos;
        suelo = new ArrayList<>();
        historial = new ArrayList<>();
    }

    public void ejecutaRonda(Vengador atacante, Enemigo atacado){
        int ataque = atacante.atacar();
        String registro = atacado.recibirDanio(atacante,ataque);
        historial.add(registro);
        murio(atacado);
    }
    public void ejecutaRonda(Enemigo atacante, Vengador atacado){
        int ataque = atacante.atacar();
        String registro = atacado.recibirDanio(atacante,ataque);
        historial.add(registro);
        murio(atacado);
    }
    public void ejecutaRonda(Vengador armado, Enemigo descuidado, Arma arma){
        historial.add(arma.usar(armado));
        ejecutaRonda(armado,descuidado);
    }

    public void ejecutaRonda(Vengador curado, Personaje sorprendido, Pocion vida){
        termino();
        historial.add(vida.usar(curado));
        historial.add(sorprendido.devolverNombre() + "quedo con la sed XD");
    }

    private void murio(Vengador morido){
        if(!morido.estaVivo()){
            suelo.addAll(morido.soltarInventario());
            equipo.sacarintegrante(morido);
            historial.add(morido.devolverNombre()+" ha muerto.");
        }
    }
    private void murio(Enemigo morido){
        if(!morido.estaVivo()){
            malos.remove(morido);
            historial.add(morido.devolverNombre()+" ha muerto.");
        }
    }

    public void consultarObjetosSuelo(){
        if(suelo.isEmpty()){
            System.out.println("No hay objetos en el suelo.");
        }
        System.out.println("========== OBJETOS EN EL SUELOOOOOOOO ===========");
        for(Objeto x : suelo){
            System.out.println(x.mostrarMensaje());
        }
        System.out.println();
    }

    public void consultarHistorial(){
        if(historial.isEmpty()){
            System.out.println("No hay historial.");
        }
        System.out.println("========== HISTORIAAAAAAAAAAAL ===========");
        for(String x : historial){
            System.out.println(x);
        }
        System.out.println();
    }

    public void termino(){
        if(equipo.devolverIntegrantes().isEmpty() || malos.isEmpty()){
            equipo.disolver();
            equipo=null;
            if(malos.isEmpty()){
                throw new IllegalArgumentException("Mazamorra terminada. Los integrantes vencieron.");
            }
            throw new IllegalArgumentException("Mazamorra terminada. Los malos vencieron.");
        }

    }




}
