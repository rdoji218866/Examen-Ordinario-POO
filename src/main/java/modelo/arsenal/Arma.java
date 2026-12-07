package modelo.arsenal;

import modelo.jugador.buenos.Vengador;

public class Arma extends Objeto{
    private int danioBase;
    private int cantidadBalas;
    public Arma(int peso, int danioBase, int cantidadBalas){
        super(peso);
        if(cantidadBalas <= 0 || danioBase <= 0){
            throw new IllegalArgumentException
                    ("La cantidad de balas y el danio base debe ser mayor a 1");
        }
        this.danioBase = danioBase;
        this.cantidadBalas = cantidadBalas;
    }

    public String mostrarMensaje(){
        return "Una arma que hace "+danioBase+" de danio. Municion: "+cantidadBalas;
    }

    @Override
    public String usar(Vengador el){
        if(cantidadBalas == 0){
            throw new IllegalStateException("Ya no hay municion");
        }
        cantidadBalas--;
        el.establecerDanioBase(danioBase);
        return "Arma utilizadad por "+ el.devolverNombre();
    }
}
