package modelo.jugador.malos;

import modelo.jugador.Personaje;

public abstract class Enemigo extends Personaje {
    protected Enemigo(String nombre, int nivel){
        super(nombre,nivel);
    }
}
