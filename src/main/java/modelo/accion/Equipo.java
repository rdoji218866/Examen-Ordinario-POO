package modelo.accion;

import modelo.jugador.buenos.Vengador;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Equipo {
    private List<Vengador> integrantes;

    public Equipo(){
        this.integrantes = new ArrayList<>();
    }

    public List<Vengador> devolverIntegrantes(){
        return integrantes;
    }

    public void mostrarIntegrantes(){
        if(integrantes.isEmpty()){
            throw new IllegalStateException("No hay integrantes en el equipo.");
        }
        System.out.println("======== INTEGRANTES ========");
        int i = 1;
        for (Vengador x : integrantes){
            System.out.println(i+". "+x.devolverNombre()+" - "+x.devolverNivel());
            i++;
        }
    }

    public void agregarIntegrante(Vengador v){
        if(integrantes.size() == 3){
            throw new IllegalStateException("El equipo esta lleno.");
        }
        System.out.println(v.devolverNombre() + " fue agregado al equipo");
        integrantes.add(v);
    }

    public void sacarintegrante(Vengador v){
        integrantes.remove(v);
    }

    // Disolver el equipo no elimina a los personajes, solo quedan sin equipo.
    public void disolver(){
        integrantes.clear();
    }

    public void correrIntegrante(){
        if(integrantes.isEmpty()){
            throw new IllegalStateException("No hay integrantes en el equipo.");
        }
        mostrarIntegrantes();
        int opcion = escogerOpcion();
        Vengador v = integrantes.get(opcion);
        integrantes.remove(opcion);
        System.out.println();
    }

    protected int escogerOpcion(){
        Scanner leer = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("Escoja un numero del 1 al "+ integrantes.size()+".");
            opcion = leer.nextInt();
        }while(opcion < 1 || opcion > integrantes.size());
        return opcion - 1 ;
    }

}
