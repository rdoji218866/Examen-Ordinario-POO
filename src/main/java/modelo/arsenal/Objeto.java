package modelo.arsenal;

import modelo.jugador.buenos.Vengador;

public abstract class Objeto {
    private int peso;

    protected Objeto (int peso){
        if(peso <= 0 || peso > 40){
            throw new IllegalArgumentException
                    ("El peso del objeto debe estar en un rango de 1 a 20 unidades");
        }
        this.peso = peso;
    }
    public int devolverPeso(){
        return peso;
    }

    public abstract String mostrarMensaje();

    public abstract String usar(Vengador el);

}
